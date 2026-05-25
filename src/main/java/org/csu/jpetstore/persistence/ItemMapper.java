package org.csu.jpetstore.persistence;

import org.csu.jpetstore.domain.Item;

import java.util.List;
import java.util.Map;

public interface ItemMapper {
    void updateInventoryQuantity(Map<String, Object> param);

    int getInventoryQuantity(String itemId);

    List<Item> getItemListByProduct(String productId);

    Item getItem(String itemId);

    void insertItem(Item item);

    void insertInventory(String itemId,int quantity);

    void updateItem(Item item);

    void deleteItem(String itemId);
}
