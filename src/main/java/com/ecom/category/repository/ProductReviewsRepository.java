package com.ecom.category.repository;

import com.ecom.category.entity.ProductReviews;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductReviewsRepository extends JpaRepository<ProductReviews, Long> {
}
