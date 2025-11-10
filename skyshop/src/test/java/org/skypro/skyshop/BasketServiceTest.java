package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    void addProductToBasket_WhenProductDoesNotExist_ShouldThrowException() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();
        when(storageService.getProductById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NoSuchProductException.class,
                () -> basketService.addProductToBasket(nonExistentId));
    }

    @Test
    void addProductToBasket_WhenProductExists_ShouldAddToBasket() {
        // Arrange
        UUID appleId = UUID.randomUUID();
        SimpleProduct apple = new SimpleProduct(appleId, "Яблоко", 50);

        when(storageService.getProductById(appleId)).thenReturn(Optional.of(apple));

        // Act
        basketService.addProductToBasket(appleId);

        // Assert
        verify(productBasket, times(1)).addProduct(appleId);
    }

    @Test
    void getUserBasket_WhenBasketIsEmpty_ShouldReturnEmptyUserBasket() {
        // Arrange
        when(productBasket.getProducts()).thenReturn(Collections.emptyMap());

        // Act
        UserBasket userBasket = basketService.getUserBasket();

        // Assert
        assertNotNull(userBasket);
        assertTrue(userBasket.getItems().isEmpty());
        assertEquals(0, userBasket.getTotal());
    }

    @Test
    void getUserBasket_WhenBasketHasProducts_ShouldReturnCorrectUserBasket() {
        // Arrange
        UUID appleId = UUID.randomUUID();
        UUID bananaId = UUID.randomUUID();

        SimpleProduct apple = new SimpleProduct(appleId, "Яблоко", 50);
        SimpleProduct banana = new SimpleProduct(bananaId, "Банан", 70);

        Map<UUID, Integer> basketProducts = new HashMap<>();
        basketProducts.put(appleId, 2);
        basketProducts.put(bananaId, 1);

        when(productBasket.getProducts()).thenReturn(basketProducts);
        when(storageService.getProductById(appleId)).thenReturn(Optional.of(apple));
        when(storageService.getProductById(bananaId)).thenReturn(Optional.of(banana));

        // Act
        UserBasket userBasket = basketService.getUserBasket();

        // Assert
        assertNotNull(userBasket);
        assertEquals(2, userBasket.getItems().size());
        assertEquals(170, userBasket.getTotal()); // 2*50 + 1*70 = 170
    }

    @Test
    void getUserBasket_WhenProductInBasketButNotInStorage_ShouldThrowException() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();

        Map<UUID, Integer> basketProducts = new HashMap<>();
        basketProducts.put(nonExistentId, 1);

        when(productBasket.getProducts()).thenReturn(basketProducts);
        when(storageService.getProductById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalStateException.class,
                () -> basketService.getUserBasket());
    }
}