package org.example.examenspringboot.services;

import org.example.examenspringboot.exception.ItemAlreadyExistsException;
import org.example.examenspringboot.model.Estadistic;
import org.example.examenspringboot.model.Item;
import org.example.examenspringboot.repository.ItemsRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    public final ItemsRepository itemsRepository;
    public ItemService(ItemsRepository itemsRepository) {
        this.itemsRepository = itemsRepository;
    }

    public Optional<Item> findById(Integer id) {
        return itemsRepository.findById(id);
    }

    public Item save(Item item) {
        if (item.getId() != null && itemsRepository.findById(item.getId()).isPresent()) {
            throw new ItemAlreadyExistsException("Item with id " + item.getId() + " already exists.");
        }
        return itemsRepository.save(item);
    }

    public void deleteById(Integer id) {
        itemsRepository.deleteById(id);
    }

    public List<Item> findAll() {
        return itemsRepository.findAll();
    }

    public Estadistic estadisticas() {
        var estadisticas = new Estadistic();
        List<Item> allItems = itemsRepository.findAll();
        estadisticas.setCount(allItems.size());
        List<Item> menos100 = new ArrayList<>();
        for (Item item : allItems) {
            if (item.getCount() < 100) {
                menos100.add(item);
            }
        }
        estadisticas.setItems(menos100);
        
        List<String> manufacturers = new ArrayList<>();
        for (Item item : allItems) {
            if (item.getManufacturer() != null) {
                manufacturers.add(item.getManufacturer());
            }
        }
        estadisticas.setManufacturer(manufacturers);
        return estadisticas;
    }

    public List<Item> findByCategory(String category) {
        return itemsRepository.findByCategory(category);
    }

    public List<Item> updateCategory(String category, String newCategory) {
        List<Item> items = itemsRepository.findByCategory(category);
        List<Item> updatedItems = new ArrayList<>();
        for (Item item : items) {
            item.setCategory(newCategory);
            updatedItems.add(itemsRepository.save(item));
        }
        return updatedItems;
    }
}
