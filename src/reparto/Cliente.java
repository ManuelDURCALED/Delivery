package reparto;

import reparto.Pedido;

/**
 * Clase cliente que simula al cliente que realiza un pedido
 * @author Manuel
 * @version v1.0
 * @since 21.04.26
 * @see Producto
 */
public class Cliente {
    private String nombre;
    private String direccion;
    private int edad;

    public Cliente(String nombre, String direccion, int edad ) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.edad = edad;
    }

    public Pedido crearPedido() {
        return new Pedido();
    }

    public String getNombre() {
        return nombre;
    }
}