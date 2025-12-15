package com.ecom.category.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(
        name = "wishlist",
        schema = "ecommerce",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_user_product_wishlist", columnNames = {"user_id", "product_id"})
        }
)
@Getter
@Setter
public class Wishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "created_at")
    private Date createdAt;

    @Column(name = "notes")
    private String notes;

    @Column(name = "priority")
    private Long priority;
}
