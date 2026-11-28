# Ejecutar pruebas
```shell
curl localhost:8080/productos
curl -X POST localhost:8080/admin/cache/reload                     # 401
curl -X POST -u admin:cambiame localhost:8080/admin/cache/reload   # 200 con el resultado
curl localhost:8080/productos                                      # precios nuevos
```

## Docker

```
services:
  microservicio:
    image: mi-microservicio
    environment:
      CACHE_ADMIN_PASSWORD: ${CACHE_ADMIN_PASSWORD}
``` 