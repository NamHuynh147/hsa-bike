package ceb.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class InvoiceDetails {
    @Column(name = "InvoiceDetailsId")
    @Id
    @GeneratedValue
    private long id;
    @ManyToOne
    @JoinColumn(name = "productId")
    private Product product;
    private short quantity;
    private double price;
    public long getId() {
        return id;
    }
    public double getPrice() {
        return price;
    }
    public Product getProduct() {
        return product;
    }
    public short getQuantity() {
        return quantity;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
    public void setQuantity(short quantity) {
        this.quantity = quantity;
    }
    public void setId(long id) {
        this.id = id;
    }
}
