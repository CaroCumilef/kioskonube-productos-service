# kioskonube-productos-service (puerto 8081)

Catálogo de productos (PostgreSQL RDS, schema `productos`).
Cada vez que un usuario ve el detalle de un producto publica `PRODUCTO_VISTO` en el tópico Kafka `kioskonube.navegacion`
(key = usuarioId, para mantener el orden de los eventos de cada usuario en una misma partición).

| Método | Ruta | Descripción |
|---|---|---|
| GET | /productos?categoria= | Listar catálogo |
| GET | /productos/{id} | Detalle (publica PRODUCTO_VISTO) |
