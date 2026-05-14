package com.bt.bt3ss15.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    long countByCategoryAndStatus(String category, String status);
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.price = p.price * (1 - :discount/100) WHERE p.category = :category AND p.status = 'ACTIVE'")
    int updatePriceByCategory(@Param("category") String category, @Param("discount") double discount);
}