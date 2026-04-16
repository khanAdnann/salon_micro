package com.catagory.service;


import java.util.Set;

import com.catagory.model.Category;
import com.catagory.payload.dto.SalonDto;

public interface CategoryService {


    Category createCategory(Category category,SalonDto salonDto) throws Exception;

    Category getCategoryById(Long id) throws Exception;


    Category updateCategory(Long id, Category category) throws Exception;

     void deleteCategory(Long id, Long salonId) throws Exception;

     Set<Category> getAllCategoriesBySalonId(Long salonId) throws Exception;

}
