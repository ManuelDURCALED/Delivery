package reparto;

public class Repartidor {
    private String nombre;
    private boolean disponible;

    public Repartidor(String nombre) {
        this.nombre = nombre;
        this.disponible = true;
    }

    public void asignarPedido(Pedido pedido) {
        if (disponible) {
            disponible = false;
            pedido.cambiarEstado("en camino");
        } else {
            System.out.println("Repartidor no disponible");
        }
    }

    public void entregarPedido(Pedido pedido) {
        pedido.cambiarEstado("entregado");
        disponible = true;
    }
}
