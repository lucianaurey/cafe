package bo.cafeandino.repository;

import bo.cafeandino.model.Pedido;
import bo.cafeandino.model.Pedido.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository
        extends JpaRepository<Pedido, Long> {

    // SELECT * FROM pedidos WHERE estado = ? ORDER BY creado_en DESC
    List<Pedido> findByEstadoOrderByCreadoEnDesc(Estado estado);

    // Pedidos de un cliente específico
    List<Pedido> findByClienteNombreContainingIgnoreCase(String nombre);

    // Pedidos creados hoy
    List<Pedido> findByCreadoEnBetween(
            LocalDateTime inicio, LocalDateTime fin);

    // ¿Cuántos pedidos pendientes hay?
    long countByEstado(Estado estado);
}