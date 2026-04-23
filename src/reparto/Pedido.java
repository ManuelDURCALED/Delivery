package reparto;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<Producto> productos;
    private String estado; // "pendiente", "en camino", "entregado"

    public Pedido() {
        productos = new ArrayList<>();
        estado = "pendiente";
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
    }

    public String getEstado() {
        return estado;
    }
}