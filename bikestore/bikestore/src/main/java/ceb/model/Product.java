package ceb.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Product", schema = "production")
public class Product {
    @Id
    @Column (name = "ProductId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column (name = "ProductName")
    private String name;
    // private int brandId;
    // private int categoryId;
    private double modelYear;
    private double listPrice;
    @ManyToOne
    @JoinColumn(name="brandId")
    private Brand brand;
    @ManyToOne
    @JoinColumn(name="categoryId")
    private Category category;
    private String imageUrl;
    public String getImageUrl() {
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    public Brand getBrand() {
        return brand;
    }
    public void setBrand(Brand brand) {
        this.brand = brand;
    }
    public Category getCategory() {
        return category;
    }
    public void setCategory(Category category) {
        this.category = category;
    }
        
    // public int getCategoryId() {
    //     return categoryId;
    // }
    public double getListPrice() {
        return listPrice;
    }
    public double getModelYear() {
        return modelYear;
    }
    public String getName() {
        return name;
    }

    public Product() {
    }
    public Integer getId() {
        return id;
    }
    // public void setBrandId(int brandId) {
    //     this.brandId = brandId;
    // }
    // public void setCategoryId(int categoryId) {
    //     this.categoryId = categoryId;
    // }
    public void setListPrice(double listPrice) {
        this.listPrice = listPrice;
    }
    public void setModelYear(double modelYear) {
        this.modelYear = modelYear;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setId(Integer Id) {
        this.id = Id;
    }

}