package sushant.in.invoicegeneratorapi2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sushant.in.invoicegeneratorapi2.entity.Invoice;
import sushant.in.invoicegeneratorapi2.repository.InvoiceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InvoiceService {
    private final InvoiceRepository invoiceRepository;

    public Invoice saveInvoice(Invoice invoice){
        return invoiceRepository.save(invoice);
    }

    public List<Invoice> fetchInvoice(String clerkId) {
        return invoiceRepository.findByClerkId(clerkId);
    }

    public void removeInvoice(String invoiceId, String clerkId){
        Invoice existingInvoice = invoiceRepository.findByClerkIdAndId(clerkId, invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice Not Found: "+invoiceId));
        invoiceRepository.delete(existingInvoice);
    }
}
