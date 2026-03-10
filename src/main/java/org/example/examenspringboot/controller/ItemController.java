package org.example.examenspringboot.controller;

import org.example.examenspringboot.exception.ItemAlreadyExistsException;
import org.example.examenspringboot.model.Estadistic;
import org.example.examenspringboot.model.Item;
import org.example.examenspringboot.services.ItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store")
class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/items")
    public List<Item> getAllItems() {
        return itemService.findAll();
    }

    @GetMapping("/item/{id}")
    public Item getItemById(@PathVariable Integer id) {
        return itemService.findById(id).orElse(null);
    }

    @GetMapping("/category/{category}")
    public List<Item> getItemsByCategory(@PathVariable String category) {
        return itemService.findByCategory(category);
    }


    @PostMapping("/delete/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Integer id) {
        itemService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/updateCategory/{category}/{newCategory}")
    public ResponseEntity<List<Item>> updateCategory(@PathVariable String category, @PathVariable String newCategory) {
        List<Item> updatedItems = itemService.updateCategory(category, newCategory);
        return ResponseEntity.ok(updatedItems);
    }

    @PostMapping("/items")
    public ResponseEntity<Item> save(@RequestBody Item item) {
        Item savedItem = itemService.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    @GetMapping("/estadisticas")
    public Estadistic estadisticas() {
        return itemService.estadisticas();
    }

    @ExceptionHandler(ItemAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<String> handleItemAlreadyExists(ItemAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }
}
