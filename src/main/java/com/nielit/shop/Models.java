package com.nielit.shop;

import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;

@Entity
class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long pdId;
    public String pdName;
    public String category;
    public String description;
    public Double price;
    public Integer stockQty;
    public String sellerName;
    public Product() {}
    public Product(Long id, String name, String cat, String desc, Double price, Integer stock, String seller) {
        this.pdId = id; this.pdName = name; this.category = cat;
        this.description = desc; this.price = price; this.stockQty = stock; this.sellerName = seller;
    }
}

@Entity
@Table(name = "orders")
class CustomerOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long orderId;
    public String customerName;
    public String productName;
    public Integer quantity;
    public Double totalAmt;
    public String payMode;
    public String transactionRef;
    public String orderStatus = "CONFIRMED";
    public LocalDateTime orderDate = LocalDateTime.now();
}

@Entity
class Complain {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long complainId;
    public Long orderId;
    public String customerName;
    public String issueType;
    public String status = "OPEN";
    public String refundStatus = "PENDING";
}

interface ProductRepo extends JpaRepository<Product, Long> {}
interface OrderRepo extends JpaRepository<CustomerOrder, Long> {}
interface ComplainRepo extends JpaRepository<Complain, Long> {}
