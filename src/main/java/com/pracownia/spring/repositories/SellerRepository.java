package com.pracownia.spring.repositories;

import com.pracownia.spring.entities.Product;
import com.pracownia.spring.entities.Seller;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface SellerRepository extends CrudRepository<Seller, Integer> {

    List<Seller> findByName(String name);

    Integer countProductsById(Integer id);

    @Query("SELECT p FROM Seller s JOIN s.productsOb p WHERE s.id = :id")
    List<Product> getProductsById(int id);

    @Query("SELECT SUM(p.price) FROM Seller s JOIN s.productsOb p WHERE s.id = :id")
    Long countSumOfProductCosts(Integer id);
}
