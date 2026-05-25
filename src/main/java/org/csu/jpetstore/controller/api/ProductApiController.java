package org.csu.jpetstore.controller.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.csu.jpetstore.common.ApiResponse;
import org.csu.jpetstore.common.ResourceNotFoundException;
import org.csu.jpetstore.domain.Category;
import org.csu.jpetstore.domain.Product;
import org.csu.jpetstore.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Product", description = "Product management APIs")
public class ProductApiController {
    @Autowired
    private CatalogService catalogService;

    @GetMapping
    @Operation(summary = "List products, optionally filtered by categoryId")
    public ApiResponse<List<Product>> listProducts(@RequestParam(required = false) String categoryId) {
        if (categoryId != null && !categoryId.isEmpty()) {
            return ApiResponse.ok(catalogService.getProductListByCategory(categoryId));
        }
        List<Product> allProducts = new ArrayList<>();
        for (Category category : catalogService.getCategoryList()) {
            allProducts.addAll(catalogService.getProductListByCategory(category.getCategoryId()));
        }
        return ApiResponse.ok(allProducts);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a product by ID")
    public ApiResponse<Product> getProduct(@PathVariable String id) {
        Product product = catalogService.getProduct(id);
        if (product == null) {
            throw new ResourceNotFoundException("Product", id);
        }
        return ApiResponse.ok(product);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new product")
    public ApiResponse<Product> createProduct(@RequestBody Product product) {
        catalogService.addProduct(product);
        return ApiResponse.ok(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing product")
    public ApiResponse<Product> updateProduct(@PathVariable String id, @RequestBody Product product) {
        Product existing = catalogService.getProduct(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Product", id);
        }
        product.setProductId(id);
        catalogService.updateProduct(product);
        return ApiResponse.ok(product);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a product")
    public ApiResponse<Void> deleteProduct(@PathVariable String id) {
        catalogService.deleteProduct(id);
        return ApiResponse.ok();
    }
}
