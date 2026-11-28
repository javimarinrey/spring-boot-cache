package com.hotusa.springbootcache;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class RecargaEnCursoException extends RuntimeException {
    public RecargaEnCursoException() {
        super("Ya hay una recarga de caché en curso");
    }
}
