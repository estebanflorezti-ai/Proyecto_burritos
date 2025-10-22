package umanizales.edu.co.burritos.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Pedido {
    private String id;
    private LocalDateTime fechaPedido;
    private Cliente cliente;
    private List<LineaPedido> lineasPedido;
    private Factura factura;
    private String estado;
    private String direccionEntrega;
    private String notas;
}
