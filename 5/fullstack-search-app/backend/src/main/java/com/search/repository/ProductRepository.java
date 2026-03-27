package com.search.repository;

import com.search.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Using stored procedure for search
    @Procedure(name = "sp_SearchProducts")
    List<Product> searchProducts(@Param("keyword") String keyword);
    
    // Simple JPQL search as fallback
    List<Product> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
        String name, String description);
}
