package stefy.unibe.pedidos.services.implementation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import stefy.unibe.pedidos.Repository.PedidoRepository;
import stefy.unibe.pedidos.dtos.PedidoDto;
import stefy.unibe.pedidos.models.EstadoPedido;
import stefy.unibe.pedidos.models.Pedido;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    @Override
    public List<PedidoDto> findAll() {
        return pedidoRepository.findAll()
                .stream().map(this::toDto).toList();
    }

    @Override
    public PedidoDto findById(Long id) {
        return pedidoRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
    }

    @Override
    public List<PedidoDto> findByNombre(String nombre) {
        return pedidoRepository.findByClienteNombreContainingIgnoreCase(nombre)
                .stream().map(this::toDto).toList();
    }

    @Override
    public PedidoDto createPedido(PedidoDto dto) {
        if (dto.getNumeroPedido() == null || dto.getNumeroPedido().isBlank())
            throw new IllegalArgumentException("El número de pedido es obligatorio");
        if (dto.getClienteNombre() == null || dto.getClienteNombre().isBlank())
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        if (dto.getCantidad() == null || dto.getCantidad() <= 0)
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        return toDto(pedidoRepository.save(toEntity(dto)));
    }

    @Override
    public PedidoDto update(Long id, PedidoDto dto) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
        pedido.setNumeroPedido(dto.getNumeroPedido());
        pedido.setFechaPedido(dto.getFechaPedido());
        pedido.setClienteIdentificacion(dto.getClienteIdentificacion());
        pedido.setClienteNombre(dto.getClienteNombre());
        pedido.setProductoCodigo(dto.getProductoCodigo());
        pedido.setProductoNombre(dto.getProductoNombre());
        pedido.setCantidad(dto.getCantidad());
        pedido.setPrecioUnitario(dto.getPrecioUnitario());
        pedido.setTotal(dto.getTotal());
        pedido.setEstado(dto.getEstado());
        return toDto(pedidoRepository.save(pedido));
    }

    @Override
    public void delete(Long id) {
        pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
        pedidoRepository.deleteById(id);
    }

    @Override
    public PedidoDto patchEstado(Long id, EstadoPedido estado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
        pedido.setEstado(estado);
        return toDto(pedidoRepository.save(pedido));
    }

    private PedidoDto toDto(Pedido p) {
        return PedidoDto.builder()
                .numeroPedido(p.getNumeroPedido())
                .fechaPedido(p.getFechaPedido())
                .clienteIdentificacion(p.getClienteIdentificacion())
                .clienteNombre(p.getClienteNombre())
                .productoCodigo(p.getProductoCodigo())
                .productoNombre(p.getProductoNombre())
                .cantidad(p.getCantidad())
                .precioUnitario(p.getPrecioUnitario())
                .total(p.getTotal())
                .estado(p.getEstado())
                .build();
    }

    private Pedido toEntity(PedidoDto dto) {
        return Pedido.builder()
                .numeroPedido(dto.getNumeroPedido())
                .fechaPedido(dto.getFechaPedido())
                .clienteIdentificacion(dto.getClienteIdentificacion())
                .clienteNombre(dto.getClienteNombre())
                .productoCodigo(dto.getProductoCodigo())
                .productoNombre(dto.getProductoNombre())
                .cantidad(dto.getCantidad())
                .precioUnitario(dto.getPrecioUnitario())
                .total(dto.getTotal())
                .estado(dto.getEstado())
                .build();
    }
}