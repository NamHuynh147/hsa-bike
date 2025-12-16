package ceb.model;

import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Category", schema = "production")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CategoryId")
    private int id;
    @Column(name = "CategoryName")
    private String name;
    @OneToMany(mappedBy = "category")
    private List<Product> products;
    public List<Product> getProducts(){
        return products;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public void setId(int id){
        this.id =id;
    }
    public void setName(String name){
        this.name = name;
    }
}
