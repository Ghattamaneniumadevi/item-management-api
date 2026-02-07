package com.example.itemapi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.itemapi.model.Item;

@Service
public class ItemService {

   
    private final List<Item> itemList = new ArrayList<>();

    
    private Long idCounter = 1L;

    
    public Item addItem(Item item) {
        item.setId(idCounter++);
        itemList.add(item);
        return item;
    }

   
    public Item getItemById(Long id) {
        for (Item item : itemList) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    
    public List<Item> getAllItems() {
        return itemList;
    }

   
    public Item updateItem(Long id, Item updatedItem) {
        for (Item item : itemList) {
            if (item.getId().equals(id)) {
                item.setName(updatedItem.getName());
                item.setDescription(updatedItem.getDescription());
                return item;
            }
        }
        return null;
    }

   
    public boolean deleteItem(Long id) {
        return itemList.removeIf(item -> item.getId().equals(id));
    }
}
