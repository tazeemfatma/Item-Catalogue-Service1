package com.example.Item_Catalogue_Service1;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepo extends JpaRepository<Item, String> {

    Item findByItemId(String itemId);
}
