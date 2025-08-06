package com.fiap.notification_service;

public record TaskCreatedNotification(
        String to,
        String userName,
        String taskTitle,
        String taskDescription
) {

}