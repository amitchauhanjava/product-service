package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class OrdersDto {

    private Long id;

    private UsersDto user;

    private String status;

    private BigDecimal totalAmount;

    private String shippingAddress;

    private String paymentMethod;

    private String paymentStatus;

    private Date createdAt;

    private Date updatedAt;
}
