package kg.avo.app.service;

import kg.avo.app.dto.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto createProduct(ProductDto dto);

    List<ProductDto> getProductsByCompany(Long companyId);

    ProductDto updateProduct(Long id, ProductDto dto);

    void deleteProduct(Long id);

}
