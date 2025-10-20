package com.example.demoorm.Repository;

import com.example.demoorm.Entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {




    List<Product> findByCategoryOrderByPriceDesc(String category);


    List<Product> findByQuantityGreaterThanEqual(Integer quantity);


    List<Product> findByStatusIn(List<String> statuses);


    List<Product> findByNameStartingWithIgnoreCase(String prefix);


    List<Product> findByPriceLessThanAndStatus(Double price, String status);


    long countByPriceBetween(Double minPrice, Double maxPrice);


    boolean existsByNameIgnoreCase(String name);


    @Modifying
    void deleteByCategory(String category);


    List<Product> findByCreatedDateBetween(LocalDate startDate, LocalDate endDate);


    List<Product> findTop10ByOrderByPriceDesc();




    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "AND p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> searchByNameAndPriceRange(@Param("keyword") String keyword,
                                            @Param("minPrice") Double minPrice,
                                            @Param("maxPrice") Double maxPrice);


    @Query("SELECT p.category, SUM(p.price * p.quantity) FROM Product p " +
            "GROUP BY p.category")
    List<Object[]> calculateInventoryValueByCategory();


    @Query("SELECT p FROM Product p WHERE p.quantity < :threshold AND p.status = 'Available'")
    List<Product> findLowStockProducts(@Param("threshold") Integer threshold);


    @Query("SELECT p.category, AVG(p.price) FROM Product p GROUP BY p.category")
    List<Object[]> getAveragePriceByCategory();


    @Query("SELECT p FROM Product p WHERE p.createdDate >= :date ORDER BY p.createdDate DESC")
    List<Product> findRecentProducts(@Param("date") LocalDate date);


    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :amount WHERE p.code = :code")
    int updateQuantityByCode(@Param("code") String code, @Param("amount") Integer amount);


    @Query("SELECT p FROM Product p WHERE p.price > (SELECT AVG(p2.price) FROM Product p2)")
    List<Product> findProductsAboveAveragePrice();


    @Query("SELECT p.status, COUNT(p) FROM Product p GROUP BY p.status")
    List<Object[]> countProductsByStatus();


    @Query("SELECT p FROM Product p WHERE p.status = 'Available' ORDER BY p.quantity ASC")
    List<Product> findBestSellingProducts(org.springframework.data.domain.Pageable pageable);


    @Modifying
    @Query("UPDATE Product p SET p.price = p.price * (1 + :percentage / 100.0) " +
            "WHERE p.category = :category")
    int updatePriceByPercentage(@Param("category") String category,
                                @Param("percentage") Double percentage);





    @Query("SELECT p FROM Product p WHERE " +
            "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:category IS NULL OR p.category = :category) AND " +
            "(:status IS NULL OR p.status = :status) AND " +
            "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR p.price <= :maxPrice)")
    List<Product> searchDynamic(@Param("name") String name,
                                @Param("category") String category,
                                @Param("status") String status,
                                @Param("minPrice") Double minPrice,
                                @Param("maxPrice") Double maxPrice);


    @Query("SELECT p FROM Product p WHERE " +
            "(:keyword IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
            "(:status IS NULL OR p.status = :status)")
    List<Product> searchWithSorting(@Param("keyword") String keyword,
                                    @Param("status") String status,
                                    org.springframework.data.domain.Sort sort);


    @Query("SELECT p FROM Product p WHERE " +
            "(:startDate IS NULL OR p.createdDate >= :startDate) AND " +
            "(:endDate IS NULL OR p.createdDate <= :endDate) AND " +
            "(:categories IS NULL OR p.category IN :categories)")
    List<Product> filterByDateAndCategories(@Param("startDate") LocalDate startDate,
                                            @Param("endDate") LocalDate endDate,
                                            @Param("categories") List<String> categories);
}