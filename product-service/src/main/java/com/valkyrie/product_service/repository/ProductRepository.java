package com.valkyrie.product_service.repository;

import com.valkyrie.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
// import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

    List<Product> findAllBySellerId(String sellerId);

    @Modifying
    @Query("select p from Product p where lower(p.name) like %:searchName%")
    List<Product> findAllProductBySearchName(@Param("searchName") String searchName);

    void deleteAllBySellerId(String sellerId);
}
