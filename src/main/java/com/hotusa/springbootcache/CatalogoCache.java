package com.hotusa.springbootcache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class CatalogoCache {
    private static final Logger log = LoggerFactory.getLogger(CatalogoCache.class);

    public record Snapshot(Map<Long, Producto> datos, Instant cargadoEn) {
        static final Snapshot VACIO = new Snapshot(Map.of(), null);
    }

    public record ResultadoRecarga(int elementos, long duracionMs, Instant cargadoEn) {}

    private final CatalogoSource source;
    private final AtomicReference<Snapshot> snapshot = new AtomicReference<>(Snapshot.VACIO);
    private final ReentrantLock recargaLock = new ReentrantLock();

    public CatalogoCache(CatalogoSource source) {
        this.source = source;
    }

    public ResultadoRecarga recargar() {
        if (!recargaLock.tryLock()) {
            throw new RecargaEnCursoException();
        }
        try {
            long inicio = System.nanoTime();
            Map<Long, Producto> nuevos = source.cargar().stream()
                    .collect(Collectors.toUnmodifiableMap(Producto::id, Function.identity()));
            Snapshot nuevo = new Snapshot(nuevos, Instant.now());
            snapshot.set(nuevo); // sustitución atómica
            long ms = Duration.ofNanos(System.nanoTime() - inicio).toMillis();
            log.info("Caché cargada: {} elementos en {} ms", nuevos.size(), ms);
            return new ResultadoRecarga(nuevos.size(), ms, nuevo.cargadoEn());
        } finally {
            recargaLock.unlock();
        }
    }

    public Optional<Producto> buscar(Long id) {
        return Optional.ofNullable(snapshot.get().datos().get(id));
    }

    public Collection<Producto> todos() {
        return snapshot.get().datos().values();
    }

    public Snapshot estado() {
        return snapshot.get();
    }
}