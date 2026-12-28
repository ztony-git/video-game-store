package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId) {
        return categoryRepository.findById(categoryId).orElse(null);
    }

    public Category create(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            return null;
        }

        category.setCategoryId(0);

        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category) {
        Category existingCategory = getById(categoryId);
        if (existingCategory == null) {
            return null;
        }

        existingCategory.setDescription(category.getDescription());
        existingCategory.setName(category.getName());
        return categoryRepository.save(existingCategory);
    }

    public void delete(int categoryId) {
        categoryRepository.deleteById(categoryId);
    }
}
