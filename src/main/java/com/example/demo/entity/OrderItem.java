package com.example.demo.entity;

import javax.persistence.*;

@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = true)
    private Product product;

    private Integer quantity;
    private Double price;
    
    // 商品快照 - 保存下单时的商品信息
    private String productName;
    private String productImageUrl;

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductImageUrl() {
        return productImageUrl;
    }

    public void setProductImageUrl(String productImageUrl) {
        this.productImageUrl = productImageUrl;
    }

    // 计算小计的方法
    public Double getSubtotal() {
        if (price != null && quantity != null) {
            return price * quantity;
        }
        return 0.0;
    }
    
    // 获取商品名称（优先使用快照，如果没有则从product获取）
    public String getDisplayName() {
        if (productName != null && !productName.isEmpty()) {
            return productName;
        }
        return product != null ? product.getName() : "商品已下架";
    }
    
    // 获取商品图片（优先使用快照，如果没有则从product获取）
    public String getDisplayImageUrl() {
        if (productImageUrl != null && !productImageUrl.isEmpty()) {
            return productImageUrl;
        }
        return product != null ? product.getImageUrl() : "/images/placeholder.jpg";
    }
}