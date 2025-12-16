package ceb.model;

import java.util.UUID;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import jakarta.transaction.Transactional;

public interface CartRepository extends CrudRepository<Cart, UUID> {
    @Procedure
    @Modifying
    public void saveCart(String memberId, int productId,short quantity);
    @Transactional
    @Modifying
    @Query(value = "UPDATE Cart SET Quantity = :quantity, UpdatedDate = GETDATE() WHERE CartId = :id",nativeQuery = true)
    public void edit(@Param("id") UUID id, @Param("quantity") short quantity);
}