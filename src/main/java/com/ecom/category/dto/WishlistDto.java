package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class WishlistDto {

    private Long id;

    private UsersDto user;

    private ProductDto product;

    private Date createdAt;

    private String notes;

    private Long priority;
}
