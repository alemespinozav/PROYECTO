package cl.duoc.inventario_oracle_api.service;

import cl.duoc.inventario_oracle_api.model.Producto;
import cl.duoc.inventario_oracle_api.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> buscarProductoPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Producto crearProducto(Producto producto) {
        producto.setId(null);
        return productoRepository.save(producto);
    }

    public Optional<Producto> actualizarProducto(Long id, Producto datosProducto) {
        return productoRepository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setNombre(datosProducto.getNombre());
                    productoExistente.setDescripcion(datosProducto.getDescripcion());
                    productoExistente.setPrecio(datosProducto.getPrecio());
                    productoExistente.setStock(datosProducto.getStock());

                    return productoRepository.save(productoExistente);
                });
    }

    public boolean eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            return false;
        }

        productoRepository.deleteById(id);
        return true;
    }
}
