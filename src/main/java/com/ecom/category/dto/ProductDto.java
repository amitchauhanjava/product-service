package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class ProductDto {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private Integer stockQuantity = 0;

    private CategoryDto category;

    private String imageUrl;

    private Boolean active = true;

    private Date createdAt;

    private Date updatedAt;
}
