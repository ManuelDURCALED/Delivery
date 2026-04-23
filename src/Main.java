import reparto.Cliente;
import reparto.Pedido;
import reparto.Producto;
import reparto.Repartidor;

/**
 * metodo main de prueba para simular un pedido de productos
 * de un cliente
 */
public class Main {
    public static void main(String[] args) {
        Cliente cliente2= new Cliente("Pepito", "Casanova 12", 35)
        Cliente cliente = new Cliente("Antonio Helguera", "Calle Génova 12", 28);
        Repartidor repartidor = new Repartidor("Luis");

        Producto p1 = new Producto("Pizza carbonara", 10.0);
        Producto p2 = new Producto("Refresco", 2.5);

        Pedido pedido = cliente.crearPedido();
        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);

        System.out.println("Total: " + pedido.calcularTotal());

        repartidor.asignarPedido(pedido);
        System.out.println("Estado: " + pedido.getEstado());

        repartidor.entregarPedido(pedido);
        System.out.println("Estado final: " + pedido.getEstado());
    }
}