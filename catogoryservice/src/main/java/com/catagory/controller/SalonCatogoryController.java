package com.catagory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.catagory.model.Category;
import com.catagory.payload.dto.SalonDto;
import com.catagory.service.CategoryService;

@RestController
@RequestMapping("/api/catogories/salon-owners")
public class SalonCatogoryController {

    @Autowired
    private CategoryService catogoryService;

    @PostMapping("/create")
    public ResponseEntity<Category> createCategory(@RequestBody Category category, SalonDto salonDto) throws Exception {

        SalonDto salonDtox = new SalonDto();
        salonDtox.setId(1L);
        Category createdCategory = catogoryService.createCategory(category, salonDtox);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable("id") Long id) throws Exception {
        System.err.println("Deleting category with id: " + id);
        catogoryService.deleteCategory(id, 1L); // Assuming salonId is 1L for this example
        return ResponseEntity.ok("Category deleted successfully");
    }


     @PatchMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable("id") Long id, @RequestBody Category category) throws Exception {
        Category updatedCategory = catogoryService.updateCategory(id, category);
        return ResponseEntity.ok(updatedCategory);
    }

}
