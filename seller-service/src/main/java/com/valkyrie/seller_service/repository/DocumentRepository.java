package com.valkyrie.seller_service.repository;

import com.valkyrie.seller_service.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Integer> {

    @Transactional
    @Modifying
    @Query("delete from Document d where d.seller.username = :username")
    void deleteDocumentBySellerId(@Param("username") String username);
}
