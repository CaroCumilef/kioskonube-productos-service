package cl.kioskonube.productos.dto;

import cl.kioskonube.productos.domain.Producto;

import java.math.BigDecimal;

public record ProductoResponse(Long id, String nombre, String descripcion, String categoria, BigDecimal precio, String icono) {

    public static ProductoResponse desde(Producto p) {
        return new ProductoResponse(p.getId(), p.getNombre(), p.getDescripcion(), p.getCategoria(), p.getPrecio(), p.getIcono());
    }
}
