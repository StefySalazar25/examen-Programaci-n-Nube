package stefy.unibe.pedidos.dtos;

import lombok.*;
import stefy.unibe.pedidos.models.EstadoPedido;
import stefy.unibe.pedidos.models.Pedido;
import java.math.BigDecimal;
import java.time.LocalDate;
import stefy.unibe.pedidos.models.EstadoPedido;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDto {
    private String numeroPedido;
    private LocalDate fechaPedido;
    private String clienteIdentificacion;
    private String clienteNombre;
    private String productoCodigo;
    private String productoNombre;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal total;
    private EstadoPedido estado;
}