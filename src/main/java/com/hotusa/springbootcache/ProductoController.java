package com.hotusa.springbootcache;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/productos")
class ProductoController {
    private final CatalogoCache cache;

    ProductoController(CatalogoCache cache) {
        this.cache = cache;
    }

    @GetMapping
    Collection<Producto> todos() {
        return cache.todos();
    }

    @GetMapping("/{id}")
    ResponseEntity<Producto> uno(@PathVariable Long id) {
        return ResponseEntity.of(cache.buscar(id));
    }
}
