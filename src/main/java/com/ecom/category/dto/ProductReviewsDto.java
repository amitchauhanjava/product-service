package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ProductReviewsDto {

    private Long id;

    private ProductDto product;

    private UsersDto user;

    private Integer rating;

    private String comment;

    private Date createdAt;
}
