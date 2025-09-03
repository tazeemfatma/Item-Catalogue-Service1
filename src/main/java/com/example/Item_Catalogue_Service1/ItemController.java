package com.example.Item_Catalogue_Service1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class ItemController {
    @Autowired
    ItemService itemService;

    @GetMapping("/items/get/{itemId}")
    public ResponseEntity<Item> getItems(@PathVariable String itemId){
            Item item= itemService.getItemById(itemId);
            return ResponseEntity.ok(item);
    }
    @GetMapping("/items/getAll")
    public ResponseEntity<List<Item>> getAllItems() {
        List<Item> items = itemService.getAllItems();
        return ResponseEntity.ok(items);

    }

    @PostMapping("/items/add")
    public ResponseEntity<String> addItem(@RequestBody Item item){
        String status = itemService.addItem(item);

        return ResponseEntity.status(HttpStatus.CREATED).body(status);
    }

    @PatchMapping("/items/update")
    public ResponseEntity<String> updateItem(@RequestBody Item item){
        String status =  itemService.updateItem(item);
        return ResponseEntity.ok(status);
    }


}