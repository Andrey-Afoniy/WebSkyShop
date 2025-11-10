package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        initializeTestData();
    }

    private void initializeTestData() {
        // Создаем тестовые продукты
        products.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Яблоко", 50));
        products.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Банан", 70));
        products.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Апельсин", 100, 20));
        products.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Молоко", 120, 25));
        products.put(UUID.randomUUID(), new FixPriceProduct(UUID.randomUUID(), "Хлеб"));
        products.put(UUID.randomUUID(), new FixPriceProduct(UUID.randomUUID(), "Яйца"));

        // Создаем тестовые статьи
        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(),
                "Польза яблок",
                "Яблоки содержат много витаминов и полезны для здоровья. Они богаты клетчаткой и антиоксидантами."));

        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(),
                "Как выбрать бананы",
                "Выбирайте бананы с желтой кожурой без темных пятен. Зеленые бананы еще не дозрели."));

        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(),
                "Молочные продукты",
                "Молоко, йогурты и сыры богаты кальцием и важны для здоровья костей."));
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Collection<Searchable> getAllSearchables() {
        List<Searchable> searchables = new ArrayList<>();
        searchables.addAll(products.values());
        searchables.addAll(articles.values());
        return searchables;
    }
}
