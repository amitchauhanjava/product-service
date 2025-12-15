package com.ecom.category.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class NotificationPreferencesDto {

    private Long id;

    private UsersDto user;

    private Boolean emailNotifications;

    private Boolean pushNotifications;

    private Boolean smsNotifications;

    private Boolean orderUpdates;

    private Boolean priceAlerts;

    private Boolean promotionalOffers;

    private Date createdAt;

    private Date updatedAt;
}
