package servicio;

import modelo.Pedido;
import java.util.ArrayList;

public class PedidoService {

    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public void agregarPedido(Pedido p) {
        pedidos.add(p);
    }

    public void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos.");
            return;
        }

        for (Pedido p : pedidos) {
            p.mostrarPedido();
            System.out.println("---------------------");
        }
    }
}