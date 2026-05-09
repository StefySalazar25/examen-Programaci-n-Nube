package stefy.unibe.facturas.dtos;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;
import stefy.unibe.facturas.models.Facturas;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class FacturaDto {
    private String numeroFactura;

    private LocalDate fechaEmision;

    private String clienteIdentificacion;

    private String clienteNombre;

    private BigDecimal subtotal;

    private BigDecimal iva;

    private BigDecimal total;

    private Facturas.EstadoFactura estado;

}
