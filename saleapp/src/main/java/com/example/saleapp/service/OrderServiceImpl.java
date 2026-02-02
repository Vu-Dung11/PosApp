package com.example.saleapp.service;

import com.example.saleapp.dto.OrderDetailsDto;
import com.example.saleapp.dto.OrderDto;
import com.example.saleapp.entity.Order;
import com.example.saleapp.entity.OrderDetails;
import com.example.saleapp.entity.Products;
import com.example.saleapp.entity.User;
import com.example.saleapp.form.OrderCreateForm;
import com.example.saleapp.form.OrderDetailsCreateForm;
import com.example.saleapp.form.OrderDetailsUpdateForm;
import com.example.saleapp.form.OrderUpdateForm;
import com.example.saleapp.repository.OrderDetailsRepository;
import com.example.saleapp.repository.OrderRepository;
import com.example.saleapp.repository.ProductRepository;
import com.example.saleapp.repository.UserRepository;
import com.example.saleapp.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public List<OrderDto> findAll() {
        return orderRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto findById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        return convertToDTO(order);
    }

    @Override
    public List<OrderDto> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return orderRepository.findByOrderDateBetween(startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto create(OrderCreateForm form) {
        Order order = new Order();
        order.setUser(findUser(form.getUserId()));
        order.setOrderDate(form.getOrderDate() != null ? form.getOrderDate() : LocalDateTime.now());
        order.setStatus(form.getStatus() != null ? form.getStatus() : "completed");
        order.setCustomerName(form.getCustomerName());
        order.setCustomerPhone(form.getCustomerPhone());
        order.setOrderDetails(new ArrayList<>());

        double totalAmount = 0.0;
        for (OrderDetailsCreateForm detailForm : form.getDetails()) {
            totalAmount += addOrderDetail(order, detailForm);
        }

        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);
        return convertToDTO(savedOrder);
    }

    @Override
    public OrderDto update(Long id, OrderUpdateForm form) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        revertStock(order.getOrderDetails());
        orderDetailsRepository.deleteAll(order.getOrderDetails());
        order.getOrderDetails().clear();

        order.setUser(findUser(form.getUserId()));
        order.setOrderDate(form.getOrderDate());
        order.setStatus(form.getStatus());
        order.setCustomerName(form.getCustomerName());
        order.setCustomerPhone(form.getCustomerPhone());

        double totalAmount = 0.0;
        List<OrderDetails> newDetails = new ArrayList<>();
        for (OrderDetailsUpdateForm detailForm : form.getDetails()) {
            OrderDetails detail = buildOrderDetail(order, detailForm);
            newDetails.add(detail);
            totalAmount += detail.getQuantity() * detail.getPriceAtSale();
        }
        order.setOrderDetails(newDetails);
        order.setTotalAmount(totalAmount);

        Order updatedOrder = orderRepository.save(order);
        return convertToDTO(updatedOrder);
    }

    @Override
    public void delete(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        revertStock(order.getOrderDetails());
        orderRepository.deleteById(id);
    }

    @Override
    public long totalOrders() {
        return orderRepository.count();
    }

    @Override
    public Double totalRevenue() {
        return orderRepository.sumRevenue();
    }

    private double addOrderDetail(Order order, OrderDetailsCreateForm detailForm) {
        Products product = findProduct(detailForm.getProductId());
        ensureStockAvailable(product, detailForm.getQuantity());

        OrderDetails detail = new OrderDetails();
        detail.setOrder(order);
        detail.setProduct(product);
        detail.setQuantity(detailForm.getQuantity());
        detail.setPriceAtSale(detailForm.getPriceAtSale() != null ? detailForm.getPriceAtSale() : product.getSalePrice());
        order.getOrderDetails().add(detail);

        double lineAmount = detail.getQuantity() * detail.getPriceAtSale();

        product.setCurrentStock(product.getCurrentStock() - detail.getQuantity());
        productRepository.save(product);

        return lineAmount;
    }

    private OrderDetails buildOrderDetail(Order order, OrderDetailsUpdateForm detailForm) {
        Products product = findProduct(detailForm.getProductId());
        ensureStockAvailable(product, detailForm.getQuantity());

        OrderDetails detail = new OrderDetails();
        detail.setOrder(order);
        detail.setProduct(product);
        detail.setQuantity(detailForm.getQuantity());
        detail.setPriceAtSale(detailForm.getPriceAtSale() != null ? detailForm.getPriceAtSale() : product.getSalePrice());

        product.setCurrentStock(product.getCurrentStock() - detail.getQuantity());
        productRepository.save(product);

        return detail;
    }

    private User findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
    }

    private Products findProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
    }

    private void ensureStockAvailable(Products product, Integer requestedQty) {
        if (product.getCurrentStock() < requestedQty) {
            throw new RuntimeException("Insufficient stock for product: " + product.getName() +
                    ". Available: " + product.getCurrentStock() + ", Requested: " + requestedQty);
        }
    }

    private void revertStock(List<OrderDetails> details) {
        if (details == null) {
            return;
        }
        for (OrderDetails detail : details) {
            Products product = detail.getProduct();
            product.setCurrentStock(product.getCurrentStock() + detail.getQuantity());
            productRepository.save(product);
        }
    }

    private OrderDto convertToDTO(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setUserId(order.getUser().getId());
        dto.setUserName(order.getUser().getFullname());
        dto.setOrderDate(order.getOrderDate());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setStatus(order.getStatus());
        dto.setCustomerName(order.getCustomerName());
        dto.setCustomerPhone(order.getCustomerPhone());

//        if (order.getOrderDetails() != null) {
//            dto.setDetails(order.getOrderDetails().stream()
//                    .map(this::convertDetail)
//                    .collect(Collectors.toList()));
//        }
        return dto;
    }

    private OrderDetailsDto convertDetail(OrderDetails detail) {
        OrderDetailsDto dto = new OrderDetailsDto();
        dto.setId(detail.getId());
        dto.setProductId(detail.getProduct().getId());
        dto.setProductName(detail.getProduct().getName());
        dto.setProductSku(detail.getProduct().getSku());
        dto.setQuantity(detail.getQuantity());
        dto.setPriceAtSale(detail.getPriceAtSale());
        return dto;
    }
}