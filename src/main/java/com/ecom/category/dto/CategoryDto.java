package com.ecom.category.dto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class CategoryDto {

    private Long id;

    private String name;

    private String description;

    private String slug;

    private Date createdAt;
}
