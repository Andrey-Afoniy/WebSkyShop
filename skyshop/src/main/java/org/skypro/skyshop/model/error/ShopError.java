package org.skypro.skyshop.model.error;

public class ShopError {
    private final int httpStatus;
    private final String code;
    private final String message;

    public ShopError(int httpStatus, String code, String message) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }

    public int getHttpStatus() {
        return httpStatus;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}