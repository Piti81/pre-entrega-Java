package modelo;

import java.util.ArrayList;

public class Pedido {

    private static int contador = 1;

    private int id;
    private ArrayList<LineaPedido> lineas;
    private TipoEntrega tipoEntrega;

    public Pedido(TipoEntrega tipoEntrega) {
        this.id = contador++;
        this.tipoEntrega = tipoEntrega;
        this.lineas = new ArrayList<>();
    }

    public void agregarLinea(LineaPedido linea) {
        lineas.add(linea);
    }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido l : lineas) {
            total += l.calcularSubtotal();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("\nPedido #" + id + " - " + tipoEntrega);

        for (LineaPedido l : lineas) {
            System.out.println(
                l.getProducto().getNombre() + " (" + l.getProducto().getColor() + ")" +
                " x" + l.getCantidad() +
                " = $" + l.calcularSubtotal()
            );
        }

        System.out.println("TOTAL: $" + calcularTotal());
    }
}