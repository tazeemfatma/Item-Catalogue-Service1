package com.example.Item_Catalogue_Service1;

import com.example.Item_Catalogue_Service1.exception.ItemAlreadyExistExcpetion;
import com.example.Item_Catalogue_Service1.exception.ItemNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    ItemRepo itemRepo;

    public Item getItemById(String itemId) {
        return itemRepo.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException("Item not found with id: " + itemId));
    }

    public String addItem(Item item) {
        if(itemRepo.existsById(item.getItemId())){
            throw new ItemAlreadyExistExcpetion("Item already exist with id: " + item.getItemId());
        }
        Item it = itemRepo.save(item);
        return "Item added successfully with ID: " + it.getItemId();
    }

    public String updateItem(Item item) {
        getItemById(item.getItemId());
        Item it = itemRepo.save(item);
        return "Item updated successfully with ID: " + it.getItemId();
    }

    public List<Item> getAllItems() {
        List<Item> items=itemRepo.findAll();
        if(items.isEmpty()){
            throw new ItemNotFoundException("No item found");
        }
        return items;
    }
}