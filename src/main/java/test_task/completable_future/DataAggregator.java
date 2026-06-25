package test_task.completable_future;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

public class DataAggregator {

    private static final double DEFAULT_PRICE = 0.0;
    private static final String DEFAULT_DESCRIPTION = "Нет данных";
    private static final double DEFAULT_RATING = 0.0;

    private final Random random = new Random();

    public ProductInfo aggregateProductInfo(String productName) {
        CompletableFuture<Double> priceFuture = CompletableFuture
                .supplyAsync(() -> fetchPrice(productName))
                .exceptionally(ex -> DEFAULT_PRICE);

        CompletableFuture<String> descriptionFuture = CompletableFuture
                .supplyAsync(() -> fetchDescription(productName))
                .exceptionally(ex -> DEFAULT_DESCRIPTION);

        CompletableFuture<Double> ratingFuture = CompletableFuture
                .supplyAsync(() -> fetchRating(productName))
                .exceptionally(ex -> DEFAULT_RATING);

        return CompletableFuture.allOf(priceFuture, descriptionFuture, ratingFuture)
                .thenApply(v -> new ProductInfo(
                        productName,
                        priceFuture.join(),
                        descriptionFuture.join(),
                        ratingFuture.join()
                ))
                .join();
    }

    private double fetchPrice(String productName) {
        simulateDelay();
        simulateFailure("price");

        if ("Ноутбук".equals(productName)) {
            return 899.99;
        }
        return 499.99;
    }

    private String fetchDescription(String productName) {
        simulateDelay();
        simulateFailure("description");
        return "Описание товара: " + productName;
    }

    private double fetchRating(String productName) {
        simulateDelay();
        simulateFailure("rating");

        if ("Ноутбук".equals(productName)) {
            return 4.7;
        }
        return 4.0;
    }

    private void simulateDelay() {
        try {
            int delayMs = 1000 + random.nextInt(2001);
            Thread.sleep(delayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Сервис прерван", e);
        }
    }

    private void simulateFailure(String serviceName) {
        if (random.nextDouble() < 0.2) {
            throw new RuntimeException("Ошибка сервиса: " + serviceName);
        }
    }
}
