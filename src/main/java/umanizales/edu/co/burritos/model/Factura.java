package umanizales.edu.co.burritos.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class Factura extends Documento {
    private Cliente cliente;
    private double subtotal;
    private double iva;
    private double total;
    private List<LineaPedido> lineasPedido;
}
