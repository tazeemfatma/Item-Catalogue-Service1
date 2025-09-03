package com.example.Item_Catalogue_Service1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    ItemRepo itemRepository;
    @Override
    public void run(String... args) throws Exception {
        itemRepository.save(new Item("1", "Apple", 0.99));
        itemRepository.save(new Item("2", "Banana", 0.59));
        itemRepository.save(new Item("3", "Orange", 1.29));
    }
}