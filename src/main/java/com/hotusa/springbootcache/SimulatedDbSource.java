package com.hotusa.springbootcache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Component
@ConditionalOnProperty(name = "app.cache.source", havingValue = "db", matchIfMissing = true)
class SimulatedDbSource implements CatalogoSource {
    private static final Logger log = LoggerFactory.getLogger(SimulatedDbSource.class);

    @Override
    public List<Producto> cargar() {
        log.info("Consultando base de datos (simulado)...");
        CatalogoSource.simularLatencia(1500);
        return List.of(
                new Producto(1L, "Teclado", precioAleatorio()),
                new Producto(2L, "Ratón", precioAleatorio()),
                new Producto(3L, "Monitor", precioAleatorio()));
    }

    private static BigDecimal precioAleatorio() {
        return BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(10, 500))
                .setScale(2, RoundingMode.HALF_UP);
    }
}