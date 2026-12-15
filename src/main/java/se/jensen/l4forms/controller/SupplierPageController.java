package se.jensen.l4forms.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import se.jensen.l4forms.service.SupplierService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class SupplierPageController {

    private static final Logger log = LoggerFactory.getLogger(SupplierPageController.class);
    private final SupplierService service;

    public SupplierPageController(SupplierService service) {
        this.service = service;
    }

    @GetMapping("/supplier-products")
    public String products(Model model) {
        try {
            model.addAttribute("products", service.findAll());
        } catch (RestClientException | IllegalStateException ex) {
            log.warn("Supplier request failed: {}", ex.getClass().getSimpleName());
            model.addAttribute("products", List.of());
            model.addAttribute("supplierError", "Leverantören kunde inte nås eller gav ett oväntat svar.");
        }
        return "supplier-products";
    }

    @GetMapping("/supplier-products/{id}")
    public String product(@PathVariable Long id, Model model,
                          HttpServletResponse response) {
        try {
            model.addAttribute("product", service.findById(id));

        } catch (HttpClientErrorException.NotFound ex) {
            response.setStatus(404);
            model.addAttribute("supplierError", "Produkten hittades inte.");

        } catch (RestClientException | IllegalStateException ex) {
            log.warn("Supplier request failed: {}",
                    ex.getClass().getSimpleName());

            response.setStatus(502);
            model.addAttribute("supplierError",
                    "Leverantören kunde inte nås eller gav ett oväntat svar.");
        }

        return "supplier-product-detail";
    }
}
