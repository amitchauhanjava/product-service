package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class NotificationsDto {

    private Long id;

    private UsersDto user;

    private String title;

    private String message;

    private String type;

    private Boolean isRead;

    private String metadata;

    private Date createdAt;

    private Date readAt;
}