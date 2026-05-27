package productmanagement;

import java.util.List;
import java.util.function.Predicate;

public interface ProductProcessor {

    double calculateTotalValue(List<Product> products);

    static void printProductList(List<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        products.forEach(System.out::println);
    }

    default boolean hasExpensiveProduct(List<Product> products) {
        Predicate<Product> isExpensive = product -> product.getPrice() > 100;

        boolean exists = products.stream().anyMatch(isExpensive);

        if (exists) {
            System.out.println("Các sản phẩm đắt tiền (> 100):");
            products.stream()
                    .filter(isExpensive)
                    .forEach(System.out::println);
        } else {
            System.out.println("Không có sản phẩm đắt tiền");
        }

        return exists;
    }
}