package productmanagement;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Bánh ngọt", 25.5));
        products.add(new Product("Điện thoại thông minh", 850.0));
        products.add(new Product("Sữa tươi", 12.0));
        products.add(new Product("Tai nghe không dây", 150.0));

        ProductProcessor processor = new ProductProcessorImpl();

        System.out.println("=== KIỂM TRA SẢN PHẨM ĐẮT TIỀN (Default Method) ===");
        processor.hasExpensiveProduct(products);

        System.out.println("\n=== TỔNG GIÁ TRỊ SẢN PHẨM (Abstract Method) ===");
        double total = processor.calculateTotalValue(products);
        System.out.println("Tổng giá trị của tất cả sản phẩm: " + total);

        System.out.println("\n=== TOÀN BỘ DANH SÁCH SẢN PHẨM (Static Method) ===");
        ProductProcessor.printProductList(products);
    }
}