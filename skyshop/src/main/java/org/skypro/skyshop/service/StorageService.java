package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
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
        UUID appleId = UUID.randomUUID();
        UUID bananaId = UUID.randomUUID();
        UUID orangeId = UUID.randomUUID();
        UUID milkId = UUID.randomUUID();
        UUID breadId = UUID.randomUUID();
        UUID eggsId = UUID.randomUUID();

        products.put(appleId, new SimpleProduct(appleId, "Яблоко", 50));
        products.put(bananaId, new SimpleProduct(bananaId, "Банан", 70));
        products.put(orangeId, new DiscountedProduct(orangeId, "Апельсин", 100, 20));
        products.put(milkId, new DiscountedProduct(milkId, "Молоко", 120, 25));
        products.put(breadId, new FixPriceProduct(breadId, "Хлеб"));
        products.put(eggsId, new FixPriceProduct(eggsId, "Яйца"));

        UUID appleArticleId = UUID.randomUUID();
        UUID bananaArticleId = UUID.randomUUID();
        UUID dairyArticleId = UUID.randomUUID();

        articles.put(appleArticleId, new Article(appleArticleId,
                "Польза яблок",
                "Яблоки содержат много витаминов и полезны для здоровья. Они богаты клетчаткой и антиоксидантами."));

        articles.put(bananaArticleId, new Article(bananaArticleId,
                "Как выбрать бананы",
                "Выбирайте бананы с желтой кожурой без темных пятен. Зеленые бананы еще не дозрели."));

        articles.put(dairyArticleId, new Article(dairyArticleId,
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

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

    public Product getProductByIdOrThrow(UUID id) {
        return getProductById(id)
                .orElseThrow(() -> new NoSuchProductException("Продукт с ID " + id + " не найден"));
    }

}