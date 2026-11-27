package com.merchant.core.shared.exceptions;

public enum ErrorMessage {
    INTERNAL_ERROR(500, "INTERNAL_ERROR", "Internal server error"),

    JWT_EXPIRED(401, "JWT_EXPIRED", "The session has expired"),
    JWT_MALFORMED(401, "JWT_MALFORMED", "Invalid token"),
    JWT_UNSUPPORTED(401, "JWT_UNSUPPORTED", "Token not supported"),
    JWT_INVALID_SIGNATURE(401, "JWT_INVALID_SIGNATURE", "Untrusted token"),
    JWT_EMPTY(401, "JWT_EMPTY", "No token provided"),
    JWT_INVALID_TYPE(401, "JWT_INVALID_TYPE", "Invalid token type"),
    JWT_ACCESS_REQUIRED(401, "JWT_ACCESS_REQUIRED", "An access token is required"),
    REFRESH_TOKEN_REVOKED(401, "REFRESH_TOKEN_REVOKED", "Invalid session, please sign in again"),

    EMAIL_CONFLICT(409, "EMAIL_CONFLICT", "Email is already registered"),
    USERNAME_CONFLICT(409, "USERNAME_CONFLICT", "Username is already in use"),

    INVALID_CREDENTIALS(401, "INVALID_CREDENTIALS", "Invalid credentials"),
    USER_INACTIVE(403, "USER_INACTIVE", "The user is not active"),

    USER_NOT_FOUND_ID(404, "USER_NOT_FOUND_ID", "User with id not found"),
    USER_NOT_FOUND_EMAIL(404, "USER_NOT_FOUND_EMAIL", "User with email not found"),
    USER_NOT_FOUND_USERNAME(404, "USER_NOT_FOUND_USERNAME", "User with username not found"),

    UNAUTHORIZED(401, "UNAUTHORIZED", "Unauthorized access"),

    PERSISTENCE_ERROR(400, "PERSISTENCE_ERROR", "Data integrity error"),

    ORGANIZATION_NOT_FOUND(404, "ORGANIZATION_NOT_FOUND", "Organization not found"),
    ORGANIZATION_TAX_ID_CONFLICT(409, "ORGANIZATION_TAX_ID_CONFLICT", "Organization with this tax ID already exists"),
    KYC_NOT_FOUND(404, "KYC_NOT_FOUND", "KYC record not found"),
    KYC_DOCUMENT_INVALID(400, "KYC_DOCUMENT_INVALID", "Invalid KYC document"),
    COUNTRY_NOT_SUPPORTED(400, "COUNTRY_NOT_SUPPORTED", "Country code is not supported"),
    MERCHANT_NOT_FOUND(404, "MERCHANT_NOT_FOUND", "Merchant settings not found"),
    CONTRACT_NOT_FOUND(404, "CONTRACT_NOT_FOUND", "Contract not found"),
    CONTRACT_TEMPLATE_NOT_FOUND(404, "CONTRACT_TEMPLATE_NOT_FOUND", "Contract template not found"),
    SUBSCRIPTION_PLAN_NOT_FOUND(404, "SUBSCRIPTION_PLAN_NOT_FOUND", "Subscription plan not found"),
    BATCH_NOT_FOUND(404, "BATCH_NOT_FOUND", "Batch not found"),
    CATEGORY_NOT_FOUND(404, "CATEGORY_NOT_FOUND", "Category not found"),
    PRODUCT_NOT_FOUND(404, "PRODUCT_NOT_FOUND", "Product not found"),
    HOLIDAY_NOT_FOUND(404, "HOLIDAY_NOT_FOUND", "Holiday not found"),
    REMINDER_NOT_FOUND(404, "REMINDER_NOT_FOUND", "Reminder not found"),

    ;

    private final String message;
    private final String type;
    private final int status;

    ErrorMessage() {
        this.status = 409;
        this.type = "APPLICATION_EXCEPTION";
        this.message = "Invalid or poorly formatted data.";
    }

    ErrorMessage(int status, String type, String message) {
        this.status = status;
        this.type = type;
        this.message = message;
    }

    public String getMessage() { return message; }
    public String getType() { return type; }
    public int getStatus() { return status; }

}