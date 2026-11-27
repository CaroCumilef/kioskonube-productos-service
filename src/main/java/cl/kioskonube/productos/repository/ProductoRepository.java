package cl.kioskonube.productos.repository;

import cl.kioskonube.productos.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findAllByOrderByIdAsc();

    List<Producto> findByCategoriaIgnoreCaseOrderByIdAsc(String categoria);
}
