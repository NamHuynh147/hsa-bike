package ceb.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Cart {
    @Column(name = "CartId")
    @Id
    private UUID id;
    private String memberId;
    @ManyToOne
    @JoinColumn(name = "productId")
    private Product product;
    public double getAmount(){
        return product.getListPrice() * quantity;
    }
    private short quantity;
    public UUID getId() {
        return id;
    }
    public String getMemberId() {
        return memberId;
    }
    public Product getProduct() {
        return product;
    }
    public short getQuantity() {
        return quantity;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
    public void setQuantity(short quantity) {
        this.quantity = quantity;
    }
}
