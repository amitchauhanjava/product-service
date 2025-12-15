package com.ecom.category.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(name = "users_email_key", columnNames = "email")
        }
)
@Getter
@Setter
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "email",length = 100)
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "phone")
    private String phone;

    @Column(columnDefinition = "text")
    private String address;

    @Column(length = 20)
    private String role = "USER";  // default

    @Column(name = "created_at", columnDefinition = "timestamp")
    private Date createdAt;

    @Column(name = "updated_at", columnDefinition = "timestamp")
    private Date updatedAt;
}
