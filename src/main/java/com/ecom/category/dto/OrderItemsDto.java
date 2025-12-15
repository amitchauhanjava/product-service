package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemsDto {

    private Long id;

    private OrdersDto order;

    private ProductDto product;

    private Long quantity;

    private BigDecimal price;

    private BigDecimal subtotal;
}
