package com.example.Item_Catalogue_Service1;

import com.example.Item_Catalogue_Service1.exception.ItemNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ItemControllerTest {
    @InjectMocks
    ItemController itemController;

    @Mock
    ItemService itemService;


    @Test
    public void testGetItemById(){
        Item item=Item.builder().itemId("1").itemName("apple").price(100).build();
        when(itemService.getItemById(any())).thenReturn(item);
        ResponseEntity<Item> getItem=itemController.getItems("1");
        assertEquals(getItem.getBody().getItemName(),"apple");
    }

    @Test
    public void testGeItemByIdItemNotFound(){
        when(itemService.getItemById(any())).thenThrow(new ItemNotFoundException("Item Not Found"));
        assertThrows(ItemNotFoundException.class,()->itemController.getItems("1"));
    }

}