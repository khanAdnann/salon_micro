package com.catagory.controller;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.catagory.service.CategoryService;
import com.catagory.model.Category;

@RestController
@RequestMapping("/api/catogory")
public class CatogoryController {


    @Autowired
    private CategoryService catogoryService;


    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<Category>> getAllCategoryBySalonId(@PathVariable("salonId") Long salonId) throws Exception {
        Set<Category> categories = catogoryService.getAllCategoriesBySalonId(salonId);
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable("id") Long id) throws Exception {
       Category category = catogoryService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    
   
   
}
