package cl.kioskonube.productos.service;

import cl.kioskonube.productos.domain.Producto;
import cl.kioskonube.productos.dto.ProductoResponse;
import cl.kioskonube.productos.exception.ProductoNoEncontradoException;
import cl.kioskonube.productos.messaging.event.EventoNavegacion;
import cl.kioskonube.productos.messaging.event.TipoEventoNavegacion;
import cl.kioskonube.productos.messaging.kafka.NavegacionEventPublisher;
import cl.kioskonube.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/** Lógica del catálogo. No conoce Kafka: delega la publicación en NavegacionEventPublisher. */
@Service
public class ProductoService {

    private final ProductoRepository repository;
    private final NavegacionEventPublisher publisher;

    public ProductoService(ProductoRepository repository, NavegacionEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listar(String categoria) {
        List<Producto> productos = (categoria == null || categoria.isBlank())
                ? repository.findAllByOrderByIdAsc()
                : repository.findByCategoriaIgnoreCaseOrderByIdAsc(categoria.trim());
        return productos.stream().map(ProductoResponse::desde).toList();
    }

    /** Ver el detalle de un producto genera el evento PRODUCTO_VISTO (clickstream). */
    @Transactional(readOnly = true)
    public ProductoResponse verDetalle(Long id, String usuarioId) {
        Producto p = repository.findById(id).orElseThrow(() -> new ProductoNoEncontradoException(id));
        publisher.publicar(new EventoNavegacion(
                UUID.randomUUID().toString(), "1", TipoEventoNavegacion.PRODUCTO_VISTO, usuarioId,
                p.getId(), p.getNombre(), p.getCategoria(), p.getPrecio(), null,
                "productos-service", Instant.now()));
        return ProductoResponse.desde(p);
    }
}
