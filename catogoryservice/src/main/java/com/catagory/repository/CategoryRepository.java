package com.catagory.repository;

import org.springframework.stereotype.Repository;

import com.catagory.model.Category;


import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {


        Set<Category> findBySalonId(Long salonId) throws Exception;
}
