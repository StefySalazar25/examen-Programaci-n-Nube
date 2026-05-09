package stefy.unibe.facturas.services.implementation;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import stefy.unibe.facturas.dtos.FacturaDto;
import stefy.unibe.facturas.models.Facturas;
import stefy.unibe.facturas.repository.FacturaRepository;
import stefy.unibe.facturas.services.FacturaService;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;

    @Override
    public List<FacturaDto> findAll() {
        return facturaRepository.findAll()
                .stream().map(this::toDto).toList();
    }

    @Override
    public FacturaDto findById(Long id) {
        return facturaRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada: " + id));
    }

    @Override
    public List<FacturaDto> findByNombre(String nombre) {
        return facturaRepository.findByClienteNombreContainingIgnoreCase(nombre)
                .stream().map(this::toDto).toList();
    }

    @Override
    public Page<FacturaDto> findAllPaginado(Pageable pageable) {
        return facturaRepository.findAll(pageable).map(this::toDto);
    }

    @Override
    public FacturaDto createFactura(FacturaDto dto) {
        Facturas factura = Facturas.builder()
                .numeroFactura(dto.getNumeroFactura())
                .fechaEmision(dto.getFechaEmision())
                .clienteIdentificacion(dto.getClienteIdentificacion())
                .clienteNombre(dto.getClienteNombre())
                .subtotal(dto.getSubtotal())
                .iva(dto.getIva())
                .total(dto.getTotal())
                .estado(dto.getEstado())
                .build();
        return toDto(facturaRepository.save(factura));
    }

    @Override
    public FacturaDto update(Long id, FacturaDto dto) {
        Facturas factura = facturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada: " + id));
        factura.setNumeroFactura(dto.getNumeroFactura());
        factura.setFechaEmision(dto.getFechaEmision());
        factura.setClienteIdentificacion(dto.getClienteIdentificacion());
        factura.setClienteNombre(dto.getClienteNombre());
        factura.setSubtotal(dto.getSubtotal());
        factura.setIva(dto.getIva());
        factura.setTotal(dto.getTotal());
        factura.setEstado(dto.getEstado());
        return toDto(facturaRepository.save(factura));
    }

    @Override
    public void delete(Long id) {
        facturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada: " + id));
        facturaRepository.deleteById(id);
    }

    @Override
    public FacturaDto patchEstado(Long id, Facturas.EstadoFactura estado) {
        Facturas factura = facturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada: " + id));
        factura.setEstado(estado);
        return toDto(facturaRepository.save(factura));
    }

    private FacturaDto toDto(Facturas f) {
        return FacturaDto.builder()
                .numeroFactura(f.getNumeroFactura())
                .fechaEmision(f.getFechaEmision())
                .clienteIdentificacion(f.getClienteIdentificacion())
                .clienteNombre(f.getClienteNombre())
                .subtotal(f.getSubtotal())
                .iva(f.getIva())
                .total(f.getTotal())
                .estado(f.getEstado())
                .build();
    }
}