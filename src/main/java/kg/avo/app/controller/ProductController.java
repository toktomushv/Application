package kg.avo.app.controller;

import kg.avo.app.dto.ProductDto;
import kg.avo.app.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    @GetMapping("/company/{companyId}") public List<ProductDto> byCompany(@PathVariable Long companyId) { return productService.getProductsByCompany(companyId); }
    @PostMapping public ProductDto create(@RequestBody ProductDto dto) { return productService.createProduct(dto); }
    @PutMapping("/{id}") public ProductDto update(@PathVariable Long id, @RequestBody ProductDto dto) { return productService.updateProduct(id, dto); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { productService.deleteProduct(id); }
}
