package com.ejercicio.demo.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "order_item")
@IdClass(OrderItemId.class)
@Getter
@Setter
@NoArgsConstructor
public class OrderItemEntity {
    
    @Id
    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Id
    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "product_id", nullable = false)
    private Long productId;
 
    @Column(nullable = false)
    private Integer quantity;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(5,2)")
    private Double price;

    @ManyToOne
    @JoinColumn(name = "order_id",referencedColumnName = "order_id",  insertable = false, updatable = false)
    private OrderEntity order;
    
    @OneToOne
    @JoinColumn(name = "product_id",referencedColumnName = "product_id", insertable = false, updatable = false)
    private ProductEntity product;

}
