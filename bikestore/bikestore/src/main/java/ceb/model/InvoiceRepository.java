package ceb.model;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;

public interface  InvoiceRepository extends CrudRepository<Invoice, Long> {
    @Procedure
    @Modifying
    public void addInvoice( String memberId, long invoiceId, short statusId, String givenName, String surname, String address, String phone, String email);
}