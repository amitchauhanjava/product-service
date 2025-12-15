package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class CartItemsDto {

    private Long id;

    private UsersDto user;

    private ProductDto product;

    private Integer quantity;

    private Date createdAt;
}
