package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SaleRepository extends JpaRepository<Sale, Integer> {

    List<Sale> findByProductName(String name);

    List<Sale> findByQuantityBetween(int start, int end);

    @Query("select s from Sale s where s.pricePerUnit < s.product.price")
    List<Sale> findSalesWithLowerPrice();

    List<Sale> findAllByOrderByQuantityAsc();

}