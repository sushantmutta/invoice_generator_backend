package sushant.in.invoicegeneratorapi2.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import sushant.in.invoicegeneratorapi2.entity.Invoice;

import java.util.List;
import java.util.Optional;

public interface InvoiceRepository extends MongoRepository<Invoice, String> {
        List<Invoice> findByClerkId(String id);

        Optional<Invoice> findByClerkIdAndId(String clerkId, String id);
}
