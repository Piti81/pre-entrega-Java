package app;

import modelo.*;
import servicio.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductoService productoService = new ProductoService();
        PedidoService pedidoService = new PedidoService();

        int opcion;

        do {
            try {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Agregar producto");
                System.out.println("2. Listar productos");
                System.out.println("3. Buscar/Actualizar producto por ID");
                System.out.println("4. Eliminar producto");
                System.out.println("5. Crear pedido");
                System.out.println("6. Listar pedidos");
                System.out.println("7. Buscar producto por nombre");
                System.out.println("0. Salir");

                opcion = sc.nextInt();

                switch (opcion) {

                    case 1:
                        sc.nextLine();
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();

                        System.out.print("Stock: ");
                        int stock = sc.nextInt();

                        System.out.println("Color:");
                        for (Color c : Color.values()) {
                            System.out.println(c.ordinal() + " - " + c);
                        }

                        int col = sc.nextInt();
                        Color color = Color.values()[col];

                        productoService.agregarProducto(
                                new Producto(nombre, precio, stock, color)
                        );
                        break;

                    case 2:
                        productoService.listarProductos();
                        break;

                    case 3:
                        System.out.print("ID: ");
                        int idBuscar = sc.nextInt();

                        Producto p = productoService.buscarPorId(idBuscar);

                        if (p != null) {
                            System.out.println(p);

                            System.out.print("Nuevo precio: ");
                            p.setPrecio(sc.nextDouble());

                            System.out.print("Nuevo stock: ");
                            p.setStock(sc.nextInt());
                        } else {
                            System.out.println("No encontrado");
                        }
                        break;

                    case 4:
                        System.out.print("ID a eliminar: ");
                        int idEliminar = sc.nextInt();
                        productoService.eliminarProducto(idEliminar);
                        break;   

                    case 5:
                        System.out.println("Tipo de entrega:");
                        System.out.println("1. Domicilio");
                        System.out.println("2. Retiro en local");

                        int opEntrega = sc.nextInt();
                        TipoEntrega tipo = (opEntrega == 1)
                                ? TipoEntrega.DOMICILIO
                                : TipoEntrega.RETIRO_LOCAL;

                        Pedido pedido = new Pedido(tipo);

                        String seguir;

                        do {
                            productoService.listarProductos();
                            System.out.print("ID producto: ");
                            int idProd = sc.nextInt();

                            Producto prod = productoService.buscarPorId(idProd);

                            if (prod != null) {
                                System.out.print("Cantidad: ");
                                int cant = sc.nextInt();

                                try {
                                    if (cant > prod.getStock()) {
                                        throw new StockInsuficienteException("Stock insuficiente");
                                    }

                                    pedido.agregarLinea(new LineaPedido(prod, cant));
                                    prod.setStock(prod.getStock() - cant);

                                } catch (StockInsuficienteException e) {
                                    System.out.println(e.getMessage());
                                }

                            } else {
                                System.out.println("Producto no encontrado");
                            }

                            System.out.print("Agregar otro? (s/n): ");
                            seguir = sc.next();

                        } while (seguir.equalsIgnoreCase("s"));

                        pedidoService.agregarPedido(pedido);
                        break;

                    case 6:
                        pedidoService.listarPedidos();
                        break;

                    case 7:
                        sc.nextLine();
                        System.out.print("Nombre del producto: ");
                        String nombreBuscar = sc.nextLine();

                        try {
                            Producto prod = productoService.buscarPorNombre(nombreBuscar);
                            System.out.println(prod);
                        } catch (ProductoNoEncontradoException e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error en la entrada de datos");
                sc.nextLine();
                opcion = -1;
            }

        } while (opcion != 0);

        sc.close();
    }
}