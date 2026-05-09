package stefy.unibe.facturas.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Facturas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroFactura;

    private LocalDate fechaEmision;

    private String clienteIdentificacion;

    private String clienteNombre;

    private BigDecimal subtotal = BigDecimal.ZERO;

    private BigDecimal iva = BigDecimal.ZERO;

    private BigDecimal total = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    private EstadoFactura estado = EstadoFactura.PENDIENTE;

    public enum EstadoFactura {
        PENDIENTE, PAGADA, ANULADA
    }
}
