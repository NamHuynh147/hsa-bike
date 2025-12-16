package ceb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ceb.model.Category;
import ceb.model.CategoryRepository;

@Service
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepository;
    public Iterable<Category> getCategories(){
        return categoryRepository.findAll();
    }
    public Category getCategory(int id){
        return categoryRepository.findById(id).get();
    }
}
