package com.catagory.serviceimpl;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.catagory.model.Category;
import com.catagory.payload.dto.SalonDto;
import com.catagory.repository.CategoryRepository;
import com.catagory.service.CategoryService;


@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category createCategory(Category category, SalonDto salonDto) throws Exception {
        Category newCategory = new Category();
        newCategory.setName(category.getName());
        newCategory.setId(category.getId());
        newCategory.setImage(category.getImage());
        newCategory.setSalonId(salonDto.getId());// Set other fields as needed
        return categoryRepository.save(newCategory);
    }

    @Override
    public Set<Category> getAllCategoriesBySalonId(Long salonId) throws Exception {
        return categoryRepository.findBySalonId(salonId);
    }

    @Override
    public Category getCategoryById(Long id) throws Exception {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found with id: " + id));
    }

    @Override
    public Category updateCategory(Long id, Category category) throws Exception {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found with id: " + id));

        existingCategory.setName(category.getName());
        existingCategory.setImage(category.getImage());
      
        // Update other fields as needed

        return categoryRepository.save(existingCategory);

    }

    @Override
    public void deleteCategory(Long id, Long salonId) throws Exception {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found with id: " + id));
        salonId = 1L;
        if (!existingCategory.getSalonId().equals(salonId)) {
            throw new Exception("Unauthorized to delete this category");
        }

        categoryRepository.delete(existingCategory);
    }

}
