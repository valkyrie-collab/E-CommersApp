package com.valkyrie.product_service.repository;

import com.valkyrie.product_service.model.Image;
import com.valkyrie.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ImageRepository extends JpaRepository<Image, Integer> {
    @Transactional
    void deleteAllByProduct(Product product);
}
