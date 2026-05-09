package stefy.unibe.pedidos.services.implementation;

import stefy.unibe.pedidos.dtos.PedidoDto;
import stefy.unibe.pedidos.models.EstadoPedido;
import stefy.unibe.pedidos.models.Pedido;
import java.util.List;

public interface PedidoService {
    List<PedidoDto> findAll();
    PedidoDto findById(Long id);
    List<PedidoDto> findByNombre(String nombre);
    PedidoDto createPedido(PedidoDto dto);
    PedidoDto update(Long id, PedidoDto dto);
    void delete(Long id);
    PedidoDto patchEstado(Long id, EstadoPedido estado);
}