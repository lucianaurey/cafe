package bo.cafeandino.service;

import bo.cafeandino.dto.ProductoDTO;
import bo.cafeandino.model.Categoria;
import bo.cafeandino.model.Producto;
import bo.cafeandino.repository.CategoriaRepository;
import bo.cafeandino.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;

    @Transactional(readOnly = true)
    public List<ProductoDTO> listarActivos() {
        return productoRepo.findByActivoTrue()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductoDTO obtenerPorId(Long id) {
        Producto producto = productoRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado: " + id));

        return toDTO(producto);
    }

    @Transactional(readOnly = true)
    public List<ProductoDTO> buscarPorNombre(String nombre) {
        return productoRepo.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional
    public ProductoDTO crear(ProductoDTO dto) {

        Categoria categoria = categoriaRepo.findById(dto.getCategoriaId())
                .orElseThrow(() ->
                        new RuntimeException("Categoría no encontrada"));

        Producto producto = Producto.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .activo(true)
                .categoria(categoria)
                .build();

        return toDTO(productoRepo.save(producto));
    }

    @Transactional
    public ProductoDTO actualizar(Long id, ProductoDTO dto) {

        Producto producto = productoRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado"));

        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());

        if (dto.getCategoriaId() != null) {

            Categoria categoria = categoriaRepo.findById(dto.getCategoriaId())
                    .orElseThrow(() ->
                            new RuntimeException("Categoría no encontrada"));

            producto.setCategoria(categoria);
        }

        return toDTO(productoRepo.save(producto));
    }

    @Transactional
    public void eliminar(Long id) {

        Producto producto = productoRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado"));

        producto.setActivo(false);

        productoRepo.save(producto);
    }

    private ProductoDTO toDTO(Producto producto) {

        ProductoDTO dto = new ProductoDTO();

        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        dto.setActivo(producto.getActivo());

        if (producto.getCategoria() != null) {
            dto.setCategoriaId(producto.getCategoria().getId());
            dto.setCategoriaNombre(producto.getCategoria().getNombre());
        }

        return dto;
    }
}