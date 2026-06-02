package bo.cafeandino.controller;

import bo.cafeandino.model.Pedido;
import bo.cafeandino.model.Pedido.Estado;
import bo.cafeandino.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoRepository pedidoRepo;

    // GET /api/v1/pedidos
    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepo.findAll();
    }

    // GET /api/v1/pedidos?estado=PENDIENTE
    @GetMapping("/por-estado")
    public List<Pedido> porEstado(@RequestParam Estado estado) {
        return pedidoRepo.findByEstadoOrderByCreadoEnDesc(estado);
    }

    // POST /api/v1/pedidos → crea un nuevo pedido
    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido pedido) {
        pedido.setEstado(Estado.PENDIENTE);
        return ResponseEntity.status(201).body(pedidoRepo.save(pedido));
    }

    // PATCH /api/v1/pedidos/5/estado?nuevoEstado=PAGADO
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Pedido> cambiarEstado(
            @PathVariable Long id,
            @RequestParam Estado nuevoEstado) {
        Pedido p = pedidoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no existe"));
        p.setEstado(nuevoEstado);
        return ResponseEntity.ok(pedidoRepo.save(p));
    }
}