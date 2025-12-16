package ceb.model;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    public List<Product> findAllByCategory(Category obj);
    public Page<Product> findAllByCategory(Category obj,Pageable pageable);
    public List<Product> findAllByCategoryAndIdNot(Category obj, int id);
    public List<Product> findAllByNameContains(String q);
}
