package org.example.examenspringboot.controller;

import org.example.examenspringboot.exception.ItemAlreadyExistsException;
import org.example.examenspringboot.model.Estadistic;
import org.example.examenspringboot.model.Item;
import org.example.examenspringboot.services.ItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar los items de la tienda.
 */
@RestController
@RequestMapping("/store")
class ItemController {
    private final ItemService itemService;

    /**
     * Constructor del controlador.
     *
     * @param itemService Servicio de gestión de items.
     */
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    /**
     * Obtiene todos los items disponibles.
     *
     * @return Lista de todos los items.
     */
    @GetMapping("/items")
    public List<Item> getAllItems() {
        return itemService.findAll();
    }

    /**
     * Obtiene un item por su identificador.
     *
     * @param id Identificador del item.
     * @return El item encontrado o null si no existe.
     */
    @GetMapping("/item/{id}")
    public Item getItemById(@PathVariable Integer id) {
        return itemService.findById(id).orElse(null);
    }

    /**
     * Obtiene una lista de items filtrados por categoría.
     *
     * @param category Categoría de los items a buscar.
     * @return Lista de items que pertenecen a la categoría especificada.
     */
    @GetMapping("/category/{category}")
    public List<Item> getItemsByCategory(@PathVariable String category) {
        return itemService.findByCategory(category);
    }

    /**
     * Elimina un item por su identificador.
     *
     * @param id Identificador del item a eliminar.
     * @return Respuesta vacía con estado OK.
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Integer id) {
        itemService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Actualiza la categoría de un grupo de items.
     *
     * @param category Categoría actual de los items.
     * @param newCategory Nueva categoría a asignar.
     * @return Lista de items actualizados.
     */
    @PostMapping("/updateCategory/{category}/{newCategory}")
    public ResponseEntity<List<Item>> updateCategory(@PathVariable String category, @PathVariable String newCategory) {
        List<Item> updatedItems = itemService.updateCategory(category, newCategory);
        return ResponseEntity.ok(updatedItems);
    }

    /**
     * Guarda un nuevo item en la base de datos.
     *
     * @param item Objeto Item a guardar.
     * @return El item guardado con estado CREATED.
     */
    @PostMapping("/items")
    public ResponseEntity<Item> save(@RequestBody Item item) {
        Item savedItem = itemService.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    /**
     * Obtiene estadísticas sobre los items.
     *
     * @return Objeto con las estadísticas.
     */
    @GetMapping("/estadisticas")
    public Estadistic estadisticas() {
        return itemService.estadisticas();
    }

    /**
     * Maneja la excepción cuando un item ya existe.
     *
     * @param ex Excepción capturada.
     * @return Respuesta con estado CONFLICT y mensaje de error.
     */
    @ExceptionHandler(ItemAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<String> handleItemAlreadyExists(ItemAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }
}
