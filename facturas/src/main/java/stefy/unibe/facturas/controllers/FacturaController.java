package stefy.unibe.facturas.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stefy.unibe.facturas.dtos.FacturaDto;
import stefy.unibe.facturas.models.Facturas;
import stefy.unibe.facturas.services.FacturaService;
import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaService facturaService;

    // GET todos
    @GetMapping
    public ResponseEntity<List<FacturaDto>> findAll() {
        return ResponseEntity.ok(facturaService.findAll());
    }

    // GET paginado → /api/facturas/paginado?page=0&size=5
    @GetMapping("/paginado")
    public ResponseEntity<Page<FacturaDto>> findAllPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(facturaService.findAllPaginado(PageRequest.of(page, size)));
    }

    // GET por ID
    @GetMapping("/{id}")
    public ResponseEntity<FacturaDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(facturaService.findById(id));
    }

    // GET por nombre → /api/facturas/nombre/Juan
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<FacturaDto>> findByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(facturaService.findByNombre(nombre));
    }

    // POST crear
    @PostMapping
    public ResponseEntity<FacturaDto> create(@RequestBody FacturaDto dto) {
        return ResponseEntity.ok(facturaService.createFactura(dto));
    }

    // PUT actualizar todo
    @PutMapping("/{id}")
    public ResponseEntity<FacturaDto> update(@PathVariable Long id, @RequestBody FacturaDto dto) {
        return ResponseEntity.ok(facturaService.update(id, dto));
    }

    // PATCH solo el estado → /api/facturas/1/estado?estado=PAGADA
    @PatchMapping("/{id}/estado")
    public ResponseEntity<FacturaDto> patchEstado(@PathVariable Long id,
                                                  @RequestParam Facturas.EstadoFactura estado) {
        return ResponseEntity.ok(facturaService.patchEstado(id, estado));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        facturaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}