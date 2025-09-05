package com.valkyrie.seller_service.repository;

import com.valkyrie.seller_service.model.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ImageRepository extends JpaRepository<Image, Integer> {

    @Transactional
    @Modifying
    @Query("delete from Image i where i.seller.username = :username ")
    void deleteProfileImageBySellerId(@Param("username") String username);
}
