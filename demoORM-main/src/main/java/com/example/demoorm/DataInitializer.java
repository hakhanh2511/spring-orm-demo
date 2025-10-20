package com.example.demoorm;

import com.example.demoorm.Entity.Product;
import com.example.demoorm.Repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {
            // Tạo dữ liệu mẫu
            Product p1 = new Product();
            p1.setCode("P001");
            p1.setName("Laptop Dell XPS 13");
            p1.setCategory("Electronics");
            p1.setPrice(1200.00);
            p1.setQuantity(10);
            p1.setStatus("Available");
            p1.setCreatedDate(LocalDate.now().minusDays(30));

            Product p2 = new Product();
            p2.setCode("P002");
            p2.setName("iPhone 15 Pro");
            p2.setCategory("Electronics");
            p2.setPrice(999.99);
            p2.setQuantity(5);
            p2.setStatus("Available");
            p2.setCreatedDate(LocalDate.now().minusDays(20));

            Product p3 = new Product();
            p3.setCode("P003");
            p3.setName("Samsung Galaxy S24");
            p3.setCategory("Electronics");
            p3.setPrice(899.00);
            p3.setQuantity(0);
            p3.setStatus("Out of Stock");
            p3.setCreatedDate(LocalDate.now().minusDays(15));

            Product p4 = new Product();
            p4.setCode("P004");
            p4.setName("Nike Air Max 2024");
            p4.setCategory("Fashion");
            p4.setPrice(150.00);
            p4.setQuantity(50);
            p4.setStatus("Available");
            p4.setCreatedDate(LocalDate.now().minusDays(10));

            Product p5 = new Product();
            p5.setCode("P005");
            p5.setName("Adidas Ultraboost 23");
            p5.setCategory("Fashion");
            p5.setPrice(180.00);
            p5.setQuantity(30);
            p5.setStatus("Available");
            p5.setCreatedDate(LocalDate.now().minusDays(5));

            Product p6 = new Product();
            p6.setCode("P006");
            p6.setName("MacBook Pro M3");
            p6.setCategory("Electronics");
            p6.setPrice(2499.00);
            p6.setQuantity(3);
            p6.setStatus("Available");
            p6.setCreatedDate(LocalDate.now().minusDays(2));

            Product p7 = new Product();
            p7.setCode("P007");
            p7.setName("Sony WH-1000XM5 Headphones");
            p7.setCategory("Electronics");
            p7.setPrice(399.00);
            p7.setQuantity(20);
            p7.setStatus("Available");
            p7.setCreatedDate(LocalDate.now().minusDays(7));

            Product p8 = new Product();
            p8.setCode("P008");
            p8.setName("Levi's Jeans 501");
            p8.setCategory("Fashion");
            p8.setPrice(79.99);
            p8.setQuantity(100);
            p8.setStatus("Available");
            p8.setCreatedDate(LocalDate.now().minusDays(25));

            Product p9 = new Product();
            p9.setCode("P009");
            p9.setName("Apple Watch Series 9");
            p9.setCategory("Electronics");
            p9.setPrice(429.00);
            p9.setQuantity(15);
            p9.setStatus("Available");
            p9.setCreatedDate(LocalDate.now().minusDays(12));

            Product p10 = new Product();
            p10.setCode("P010");
            p10.setName("Puma Running Shoes");
            p10.setCategory("Fashion");
            p10.setPrice(95.00);
            p10.setQuantity(2);
            p10.setStatus("Low Stock");
            p10.setCreatedDate(LocalDate.now().minusDays(3));

            // Lưu tất cả
            repository.saveAll(Arrays.asList(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10));

            System.out.println("\n" + "=".repeat(60));
            System.out.println("✓ Đã khởi tạo " + repository.count() + " sản phẩm mẫu");
            System.out.println("=".repeat(60) + "\n");

            // Test các query
            testQueries(repository);
        };
    }

    private void testQueries(ProductRepository repository) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("          TEST 20+ QUERIES MỚI");
        System.out.println("=".repeat(60) + "\n");

        // ===== DERIVED QUERIES =====
        System.out.println("━━━ DERIVED QUERY METHODS ━━━\n");


        System.out.println("1. Electronics sắp xếp theo giá (cao → thấp):");
        repository.findByCategoryOrderByPriceDesc("Electronics").forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));


        System.out.println("\n2. Sản phẩm có số lượng >= 10:");
        repository.findByQuantityGreaterThanEqual(10).forEach(p ->
                System.out.println("   → " + p.getName() + ": " + p.getQuantity() + " units"));


        System.out.println("\n3. Sản phẩm Available hoặc Low Stock:");
        repository.findByStatusIn(Arrays.asList("Available", "Low Stock")).forEach(p ->
                System.out.println("   → " + p.getName() + " [" + p.getStatus() + "]"));


        System.out.println("\n4. Sản phẩm bắt đầu với 'Apple':");
        repository.findByNameStartingWithIgnoreCase("Apple").forEach(p ->
                System.out.println("   → " + p.getName()));


        System.out.println("\n5. Sản phẩm giá < $200 và Available:");
        repository.findByPriceLessThanAndStatus(200.0, "Available").forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));


        System.out.println("\n6. Số sản phẩm có giá $100-$500: " +
                repository.countByPriceBetween(100.0, 500.0));


        System.out.println("\n7. Tồn tại 'iPhone 15 Pro'? " +
                repository.existsByNameIgnoreCase("iPhone 15 Pro"));


        System.out.println("\n8. Top 5 sản phẩm đắt nhất:");
        repository.findTop10ByOrderByPriceDesc().stream().limit(5).forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));



        System.out.println("\n\n━━━ JPQL QUERIES ━━━\n");


        System.out.println("9. Tìm 'phone' với giá $800-$1500:");
        repository.searchByNameAndPriceRange("phone", 800.0, 1500.0).forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));


        System.out.println("\n10. Tổng giá trị tồn kho theo category:");
        repository.calculateInventoryValueByCategory().forEach(row -> {
            String category = (String) row[0];
            Double totalValue = (Double) row[1];
            System.out.println("   → " + category + ": $" + String.format("%.2f", totalValue));
        });


        System.out.println("\n11. Cảnh báo Low Stock (quantity < 10):");
        repository.findLowStockProducts(10).forEach(p ->
                System.out.println("   → " + p.getName() + ": chỉ còn " + p.getQuantity() + " units"));


        System.out.println("\n12. Giá trung bình theo category:");
        repository.getAveragePriceByCategory().forEach(row -> {
            String category = (String) row[0];
            Double avgPrice = (Double) row[1];
            System.out.println("   → " + category + ": $" + String.format("%.2f", avgPrice));
        });


        System.out.println("\n13. Sản phẩm mới (tạo trong 10 ngày):");
        repository.findRecentProducts(LocalDate.now().minusDays(10)).forEach(p ->
                System.out.println("   → " + p.getName() + " (" + p.getCreatedDate() + ")"));


        System.out.println("\n14. Sản phẩm có giá trên trung bình:");
        repository.findProductsAboveAveragePrice().forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));


        System.out.println("\n15. Thống kê theo Status:");
        repository.countProductsByStatus().forEach(row -> {
            String status = (String) row[0];
            Long count = (Long) row[1];
            System.out.println("   → " + status + ": " + count + " products");
        });


        System.out.println("\n16. Top 3 sản phẩm 'bán chạy' (quantity thấp):");
        repository.findBestSellingProducts(PageRequest.of(0, 3)).forEach(p ->
                System.out.println("   → " + p.getName() + ": còn " + p.getQuantity() + " units"));


        // ===== DYNAMIC QUERIES =====
        System.out.println("\n\n━━━ DYNAMIC QUERIES ━━━\n");


        System.out.println("17. Dynamic: chỉ category='Fashion':");
        repository.searchDynamic(null, "Fashion", null, null, null).forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));


        System.out.println("\n18. Dynamic: name='air' AND price $100-$200:");
        repository.searchDynamic("air", null, null, 100.0, 200.0).forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));


        System.out.println("\n19. Dynamic: Electronics + Available + price >= $400:");
        repository.searchDynamic(null, "Electronics", "Available", 400.0, null).forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));


        System.out.println("\n20. Search 'pro' sắp xếp theo giá tăng dần:");
        repository.searchWithSorting("pro", null, Sort.by("price").ascending()).forEach(p ->
                System.out.println("   → " + p.getName() + ": $" + p.getPrice()));
    }
}