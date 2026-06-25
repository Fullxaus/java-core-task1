package test_task.completable_future;

public class DataAggregatorExample {

    public static void main(String[] args) {
        DataAggregator aggregator = new DataAggregator();

        System.out.println("Сбор данных о товаре...");
        ProductInfo productInfo = aggregator.aggregateProductInfo("Ноутбук");
        System.out.println(productInfo);
    }
}
