package org.csu.jpetstore.controller.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.csu.jpetstore.common.ApiResponse;
import org.csu.jpetstore.common.ResourceNotFoundException;
import org.csu.jpetstore.domain.Category;
import org.csu.jpetstore.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@Tag(name = "Category", description = "Category management APIs")
public class CategoryApiController {
    @Autowired
    private CatalogService catalogService;

    @GetMapping
    @Operation(summary = "List all categories")
    public ApiResponse<List<Category>> listCategories() {
        return ApiResponse.ok(catalogService.getCategoryList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a category by ID")
    public ApiResponse<Category> getCategory(@PathVariable String id) {
        Category category = catalogService.getCategory(id);
        if (category == null) {
            throw new ResourceNotFoundException("Category", id);
        }
        return ApiResponse.ok(category);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new category")
    public ApiResponse<Category> createCategory(@RequestBody Category category) {
        catalogService.addCategory(category);
        return ApiResponse.ok(category);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing category")
    public ApiResponse<Category> updateCategory(@PathVariable String id, @RequestBody Category category) {
        Category existing = catalogService.getCategory(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Category", id);
        }
        category.setCategoryId(id);
        catalogService.updateCategory(category);
        return ApiResponse.ok(category);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a category")
    public ApiResponse<Void> deleteCategory(@PathVariable String id) {
        catalogService.deleteCategory(id);
        return ApiResponse.ok();
    }
}
