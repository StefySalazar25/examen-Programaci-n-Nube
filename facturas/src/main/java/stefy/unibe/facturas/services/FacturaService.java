package stefy.unibe.facturas.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import stefy.unibe.facturas.dtos.FacturaDto;
import stefy.unibe.facturas.models.Facturas;
import java.util.List;

public interface FacturaService {
    List<FacturaDto> findAll();
    FacturaDto findById(Long id);
    List<FacturaDto> findByNombre(String nombre);
    Page<FacturaDto> findAllPaginado(Pageable pageable);
    FacturaDto createFactura(FacturaDto facturaDto);
    FacturaDto update(Long id, FacturaDto dto);
    void delete(Long id);
    FacturaDto patchEstado(Long id, Facturas.EstadoFactura estado);
}