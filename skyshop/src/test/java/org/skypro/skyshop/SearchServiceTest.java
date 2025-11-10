package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void search_WhenStorageServiceIsEmpty_ShouldReturnEmptyList() {
        // Arrange
        when(storageService.getAllSearchables()).thenReturn(Collections.emptyList());

        // Act
        Collection<SearchResult> results = searchService.search("яблоко");

        // Assert
        assertNotNull(results);
        assertTrue(results.isEmpty());
    }

    @Test
    void search_WhenNoMatchingObjects_ShouldReturnEmptyList() {
        // Arrange
        SimpleProduct banana = new SimpleProduct(UUID.randomUUID(), "Банан", 70);
        Article bananaArticle = new Article(UUID.randomUUID(), "Бананы", "Бананы богаты калием");

        List<Searchable> searchables = Arrays.asList(banana, bananaArticle);
        when(storageService.getAllSearchables()).thenReturn(searchables);

        // Act
        Collection<SearchResult> results = searchService.search("яблоко");

        // Assert
        assertNotNull(results);
        assertTrue(results.isEmpty());
    }

    @Test
    void search_WhenMatchingProductExists_ShouldReturnSearchResult() {
        // Arrange
        SimpleProduct apple = new SimpleProduct(UUID.randomUUID(), "Яблоко", 50);
        SimpleProduct banana = new SimpleProduct(UUID.randomUUID(), "Банан", 70);
        Article appleArticle = new Article(UUID.randomUUID(), "Польза яблок", "Яблоки очень полезны");

        List<Searchable> searchables = Arrays.asList(apple, banana, appleArticle);
        when(storageService.getAllSearchables()).thenReturn(searchables);

        // Act
        Collection<SearchResult> results = searchService.search("яблоко");

        // Assert
        assertNotNull(results);
        assertEquals(2, results.size());

        // Проверяем что результаты содержат ожидаемые имена
        List<String> resultNames = results.stream()
                .map(SearchResult::getName)
                .toList();
        assertTrue(resultNames.contains("Яблоко"));
        assertTrue(resultNames.contains("Польза яблок"));
    }

    @Test
    void search_WhenQueryIsCaseInsensitive_ShouldReturnResults() {
        // Arrange
        SimpleProduct apple = new SimpleProduct(UUID.randomUUID(), "Яблоко", 50);
        SimpleProduct banana = new SimpleProduct(UUID.randomUUID(), "Банан", 70);

        List<Searchable> searchables = Arrays.asList(apple, banana);
        when(storageService.getAllSearchables()).thenReturn(searchables);

        // Act
        Collection<SearchResult> results = searchService.search("ЯБЛОКО");

        // Assert
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("Яблоко", results.iterator().next().getName());
    }

    @Test
    void search_WhenQueryIsPartial_ShouldReturnResults() {
        // Arrange
        SimpleProduct apple = new SimpleProduct(UUID.randomUUID(), "Яблоко", 50);
        SimpleProduct banana = new SimpleProduct(UUID.randomUUID(), "Банан", 70);

        List<Searchable> searchables = Arrays.asList(apple, banana);
        when(storageService.getAllSearchables()).thenReturn(searchables);

        // Act
        Collection<SearchResult> results = searchService.search("ябл");

        // Assert
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("Яблоко", results.iterator().next().getName());
    }
}