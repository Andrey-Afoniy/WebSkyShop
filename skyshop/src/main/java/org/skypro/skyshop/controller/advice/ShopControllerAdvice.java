package org.skypro.skyshop.controller.advice;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.error.ShopError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.UUID;

@RestControllerAdvice
public class ShopControllerAdvice {

    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<ShopError> handleNoSuchProductException(NoSuchProductException e) {
        ShopError error = new ShopError(
                HttpStatus.NOT_FOUND.value(),
                "PRODUCT_NOT_FOUND",
                e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ShopError> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException e) {
        if (e.getRequiredType() == UUID.class) {
            String invalidValue = e.getValue() != null ? e.getValue().toString() : "null";
            ShopError error = new ShopError(
                    HttpStatus.BAD_REQUEST.value(),
                    "INVALID_UUID_FORMAT",
                    "Неверный формат UUID: " + invalidValue + ". Ожидается формат: xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx"
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        ShopError error = new ShopError(
                HttpStatus.BAD_REQUEST.value(),
                "BAD_REQUEST",
                "Неверный параметр запроса: " + e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ShopError> handleIllegalArgumentException(IllegalArgumentException e) {
        ShopError error = new ShopError(
                HttpStatus.BAD_REQUEST.value(),
                "ILLEGAL_ARGUMENT",
                e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ShopError> handleGenericException(Exception e) {
        ShopError error = new ShopError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "INTERNAL_SERVER_ERROR",
                "Внутренняя ошибка сервера: " + e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}