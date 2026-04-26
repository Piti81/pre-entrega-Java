package modelo;

public class Producto {

    private static int contador = 1;

    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private Color color;

    public Producto(String nombre, double precio, int stock, Color color) {
        this.id = contador++;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.color = color;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public Color getColor() { return color; }

    public void setPrecio(double precio) {
        if (precio > 0) this.precio = precio;
    }

    public void setStock(int stock) {
        if (stock >= 0) this.stock = stock;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + color + ") | $" + precio + " | Stock: " + stock;
    }
}