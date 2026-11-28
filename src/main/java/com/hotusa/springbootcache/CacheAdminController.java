package com.hotusa.springbootcache;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/admin/cache")
class CacheAdminController {
    private final CatalogoCache cache;

    CacheAdminController(CatalogoCache cache) {
        this.cache = cache;
    }

    @PostMapping("/reload")
    CatalogoCache.ResultadoRecarga recargar() {
        return cache.recargar();
    }

    @GetMapping("/status")
    Map<String, Object> estado() {
        var s = cache.estado();
        return Map.of("elementos", s.datos().size(),
                "cargadoEn", String.valueOf(s.cargadoEn()));
    }
}