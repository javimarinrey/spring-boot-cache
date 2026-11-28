package com.hotusa.springbootcache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

@Component
@ConditionalOnProperty(name = "app.cache.source", havingValue = "api")
class SimulatedApiSource implements CatalogoSource {
    private static final Logger log = LoggerFactory.getLogger(SimulatedApiSource.class);

    @Override
    public List<Producto> cargar() {
        log.info("Llamando a API externa (simulado)...");
        CatalogoSource.simularLatencia(2000);
        if (ThreadLocalRandom.current().nextInt(10) == 0) {
            throw new IllegalStateException("La API externa respondió 503 (simulado)");
        }
        return IntStream.rangeClosed(1, 5)
                .mapToObj(i -> new Producto((long) i, "Producto API " + i,
                        BigDecimal.valueOf(i * 9.99)))
                .toList();
    }
}
