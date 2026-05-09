package stefy.unibe.pedidos.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stefy.unibe.pedidos.dtos.PedidoDto;
import stefy.unibe.pedidos.models.EstadoPedido;
import stefy.unibe.pedidos.services.implementation.PedidoService;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<PedidoDto>> findAll() {
        return ResponseEntity.ok(pedidoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.findById(id));
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<PedidoDto>> findByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(pedidoService.findByNombre(nombre));
    }

    @PostMapping
    public ResponseEntity<PedidoDto> create(@RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.createPedido(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoDto> update(@PathVariable Long id, @RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.update(id, dto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoDto> patchEstado(@PathVariable Long id,
                                                 @RequestParam EstadoPedido estado) {
        return ResponseEntity.ok(pedidoService.patchEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pedidoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}