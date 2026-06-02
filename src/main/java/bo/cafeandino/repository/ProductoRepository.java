package bo.cafeandino.repository;

import bo.cafeandino.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductoRepository
        extends JpaRepository<Producto, Long> {

    // SELECT * FROM productos WHERE activo = true
    List<Producto> findByActivoTrue();

    // SELECT * FROM productos WHERE LOWER(nombre) LIKE %nombre%
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    // Filtrar por rango de precio
    List<Producto> findByPrecioBetweenAndActivoTrue(
            BigDecimal min, BigDecimal max);

    // Por categoría (JOIN automático)
    List<Producto> findByCategoriaIdAndActivoTrue(Long categoriaId);

    // JPQL personalizado: top 5 más vendidos
    @Query("SELECT p FROM Producto p WHERE p.stock > 0 "
         + "AND p.activo = true ORDER BY p.precio ASC")
    List<Producto> findMasBaratos(@Param("limit") int limit);
}