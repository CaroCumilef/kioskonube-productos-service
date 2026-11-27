package cl.kioskonube.productos.config;

import cl.kioskonube.productos.domain.Producto;
import cl.kioskonube.productos.repository.ProductoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/** Carga el catálogo inicial la primera vez (si la tabla está vacía). */
@Component
public class CatalogoInicial implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(CatalogoInicial.class);

    private final ProductoRepository repository;

    public CatalogoInicial(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        List<Producto> catalogo = List.of(
                new Producto("Café de grano 500 g", "Tueste medio, origen Colombia.", "Café", precio(8990), "☕"),
                new Producto("Café molido 250 g", "Tueste oscuro, ideal para cafetera italiana.", "Café", precio(4990), "☕"),
                new Producto("Cápsulas espresso x10", "Compatibles con Nespresso.", "Café", precio(3990), "☕"),
                new Producto("Té verde", "20 bolsitas.", "Té e infusiones", precio(2990), "🌿"),
                new Producto("Té negro English Breakfast", "25 bolsitas.", "Té e infusiones", precio(3190), "🍵"),
                new Producto("Infusión de manzanilla", "20 bolsitas, sin cafeína.", "Té e infusiones", precio(2490), "🌼"),
                new Producto("Taza cerámica", "Esmaltada, 350 ml.", "Accesorios", precio(5490), "🍵"),
                new Producto("Prensa francesa", "Vidrio y acero, 1 litro.", "Accesorios", precio(15990), "🫖"),
                new Producto("Molinillo manual", "Muelas cerámicas ajustables.", "Accesorios", precio(19990), "⚙️"),
                new Producto("Galletas de avena", "Caja de 12 unidades.", "Dulces", precio(3290), "🍪"),
                new Producto("Chocolate amargo 70%", "Barra de 100 g.", "Dulces", precio(2490), "🍫"),
                new Producto("Alfajores artesanales", "Caja de 6 unidades.", "Dulces", precio(4590), "🥮"));
        repository.saveAll(catalogo);
        log.info("Catálogo inicial cargado: {} productos", catalogo.size());
    }

    private static BigDecimal precio(int valor) {
        return BigDecimal.valueOf(valor);
    }
}
