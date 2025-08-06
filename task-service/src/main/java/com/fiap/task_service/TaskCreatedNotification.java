package com.fiap.task_service;

public record TaskCreatedNotification(
        String to,
        String userName,
        String taskTitle,
        String taskDescription
) {

}
