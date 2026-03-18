package org.example.requestprocessor.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.requestprocessor.model.enums.NotificationType;

public record NotificationRequest(@NotNull NotificationType type, @NotBlank String message) {}
