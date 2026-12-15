package se.jensen.l4forms.service;

import java.util.List;

import org.springframework.stereotype.Service;
import se.jensen.l4forms.client.FakeStoreClient;
import se.jensen.l4forms.dto.ExternalProductDto;

@Service
public class SupplierService {
    private final FakeStoreClient client;

    public SupplierService(FakeStoreClient client) {
        this.client = client;
    }

    public List<ExternalProductDto> findAll() {
        return client.findAll();
    }

    public ExternalProductDto findById(Long id) {
        return client.findById(id);
    }
}
