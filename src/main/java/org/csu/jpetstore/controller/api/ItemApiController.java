package org.csu.jpetstore.controller.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.csu.jpetstore.common.ApiResponse;
import org.csu.jpetstore.common.ResourceNotFoundException;
import org.csu.jpetstore.domain.Category;
import org.csu.jpetstore.domain.Item;
import org.csu.jpetstore.domain.Product;
import org.csu.jpetstore.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@Tag(name = "Item", description = "Item management APIs")
public class ItemApiController {
    @Autowired
    private CatalogService catalogService;

    @GetMapping
    @Operation(summary = "List items, optionally filtered by productId")
    public ApiResponse<List<Item>> listItems(@RequestParam(required = false) String productId) {
        if (productId != null && !productId.isEmpty()) {
            return ApiResponse.ok(catalogService.getItemListByProduct(productId));
        }
        List<Item> allItems = new ArrayList<>();
        for (Category category : catalogService.getCategoryList()) {
            for (Product product : catalogService.getProductListByCategory(category.getCategoryId())) {
                allItems.addAll(catalogService.getItemListByProduct(product.getProductId()));
            }
        }
        return ApiResponse.ok(allItems);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an item by ID")
    public ApiResponse<Item> getItem(@PathVariable String id) {
        Item item = catalogService.getItem(id);
        if (item == null) {
            throw new ResourceNotFoundException("Item", id);
        }
        return ApiResponse.ok(item);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new item")
    public ApiResponse<Item> createItem(@RequestBody Item item) {
        catalogService.addItem(item, item.getQuantity());
        return ApiResponse.ok(item);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing item")
    public ApiResponse<Item> updateItem(@PathVariable String id, @RequestBody Item item) {
        Item existing = catalogService.getItem(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Item", id);
        }
        item.setItemId(id);
        catalogService.updateItem(item);
        return ApiResponse.ok(item);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an item")
    public ApiResponse<Void> deleteItem(@PathVariable String id) {
        catalogService.deleteItem(id);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Toggle item listing status (shelf/unshelf)")
    public ApiResponse<Item> toggleItemStatus(@PathVariable String id) {
        Item item = catalogService.getItem(id);
        if (item == null) {
            throw new ResourceNotFoundException("Item", id);
        }
        item.setStatus("1".equals(item.getStatus()) ? "0" : "1");
        catalogService.updateItem(item);
        return ApiResponse.ok(item);
    }
}
