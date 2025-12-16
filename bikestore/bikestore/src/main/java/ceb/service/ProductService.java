package ceb.service;

import java.util.List;
import ceb.model.Category;

import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;
    
import ceb.model.Product;
import ceb.model.ProductRepository;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;
    public void delete(int id){
        productRepository.deleteById(id);
    }
    public Product save(Product obj){
        return productRepository.save(obj);
    }
    public Iterable<Product> getProducts(){
        return productRepository.findAll();
    }
    public Page<Product> getProducts(Pageable pageable){
        return productRepository.findAll(pageable);
    }
    public Page<Product> getProductsByCategory(Category obj, Pageable pageable){
        return productRepository.findAllByCategory(obj, pageable);
    }
    public List<Product> getProductsByCategory(Category obj){
        return productRepository.findAllByCategory(obj);
    }
    public List<Product> getProductsRelation(Category category, int id){
        return productRepository.findAllByCategoryAndIdNot(category, id);
    }
    public List<Product> searchProduct(String q){
        return productRepository.findAllByNameContains(q);
    }
    public Product getProduct(int id){
        return productRepository.findById(id).get();
    }
}