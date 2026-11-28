package com.hotusa.springbootcache;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
class CacheInitializer implements ApplicationRunner {
    private final CatalogoCache cache;

    CacheInitializer(CatalogoCache cache) {
        this.cache = cache;
    }

    @Override
    public void run(ApplicationArguments args) {
        cache.recargar();
    }
}