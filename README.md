🪑 Gestión de una tienda de muebles en Java

📌 Descripción

Este proyecto consiste en una aplicación desarrollada en Java que permite gestionar productos de una tienda de muebles y realizar pedidos de clientes.

El sistema permite:

* Registrar productos
* Listar productos
* Buscar y actualizar productos
* Eliminar productos
* Crear pedidos con múltiples productos
* Gestionar stock
* Manejar excepciones personalizadas

🎯 Objetivo

Aplicar conceptos de programación en Java como:

* Variables y operadores
* Programación Orientada a Objetos (POO)
* Colecciones (`ArrayList`)
* Encapsulamiento
* Uso de `enum`
* Manejo de excepciones
* Organización en paquetes

🧩 Estructura del Proyecto


src/
 ├── modelo/
 │    ├── Producto.java
 │    ├── LineaPedido.java
 │    ├── Pedido.java
 │    ├── TipoEntrega.java
 │    ├── Color.java
 │    ├── ProductoNoEncontradoException.java
 │    └── StockInsuficienteException.java
 ├── servicio/
 │    ├── ProductoService.java
 │    └── PedidoService.java
 └── app/
      └── Main.java
```


🪑 Productos

En la tienda se trabaja con los siguientes tipos de muebles:

* Biblioteca árbol
* Mesa de luz flotante
* Botinero
* Recibidor
* Zapatero

🎨 Colores disponibles para los modelos

* BLANCO
* WENGUE
* OLMO_FINLANDES
* NEGRO
* ROBLE_MIEL

🚚 Tipos de entrega de los muebles

* DOMICILIO
* RETIRO_LOCAL

⚙️ Funcionalidades

📦 Gestión de Productos

* Alta de productos con nombre, precio, stock y color
* Listado de productos
* Búsqueda por ID
* Búsqueda por nombre (con excepción)
* Actualización de precio y stock
* Eliminación de productos con confirmación

🔍 Búsqueda de Productos

Se implementa un método que lanza una excepción personalizada si el producto no existe:

```java
public Producto buscarPorNombre(String nombre) throws ProductoNoEncontradoException
```

❌ Eliminación de Productos

* Se elimina por ID
* Se valida existencia
* Se solicita confirmación al usuario antes de eliminar

🧾 Gestión de Pedidos

* Creación de pedidos con múltiples productos
* Selección de tipo de entrega
* Validación de stock
* Descuento automático de stock
* Cálculo de total


⚠️ Manejo de Excepciones

 ✔ ProductoNoEncontradoException

Figura cuando no se encuentra un producto por nombre.

✔ StockInsuficienteException

Se visualiza cuando se intenta comprar más cantidad de la disponible en stock.


🖥️ Ejecución

1. Ejecutar la clase `Main`
2. Utilizar el menú interactivo para operar el sistema


📋 Menú Principal

1. Agregar producto
2. Listar productos
3. Buscar/Actualizar producto
4. Eliminar producto
5. Crear pedido
6. Listar pedidos
7. Buscar producto por nombre
0. Salir



