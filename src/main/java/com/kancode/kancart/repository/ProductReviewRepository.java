package com.kancode.kancart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kancode.kancart.entity.ProductReview;

public interface ProductReviewRepository extends JpaRepository<ProductReview,Long> {

}
