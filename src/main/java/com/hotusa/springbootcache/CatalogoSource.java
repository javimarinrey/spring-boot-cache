package com.hotusa.springbootcache;

import java.util.List;

public interface CatalogoSource {
    List<Producto> cargar();

    static void simularLatencia(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Carga interrumpida", e);
        }
    }
}