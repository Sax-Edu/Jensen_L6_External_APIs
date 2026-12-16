package se.jensen.l4forms.client;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.core.ParameterizedTypeReference;
import se.jensen.l4forms.dto.ExternalProductDto;

@Component
public class FakeStoreClient {

    private final RestClient client;

    public FakeStoreClient(RestClient supplierRestClient) {
        this.client = supplierRestClient;
    }

    public List<ExternalProductDto> findAll() {
        var products = client.get()
                .uri("/products").retrieve()
                .body(new ParameterizedTypeReference<List<ExternalProductDto>>() {
                });
        if (products == null) throw new IllegalStateException("Empty supplier response");
        return products;
    }

    public ExternalProductDto findById(Long id) {
        var product = client.get()
                .uri("/products/{id}", id)
                .retrieve()
                .body(ExternalProductDto.class);

        if (product == null || product.id() == null) {
            throw new IllegalStateException(
                    "Empty or invalid supplier response");
        }

        return product;
    }

}
