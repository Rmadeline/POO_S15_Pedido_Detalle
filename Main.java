public class Main {
    public static void main(String[] args) {
        Producto laptop = new Producto("P-01", "Laptop 14 pulgadas", 750.00);
        Producto mouse = new Producto("P-02", "Mouse Inalambrico", 25.50);

        Pedido pedido = new Pedido("PED-2026-01", "Cliente 1");
        pedido.agregarDetalle(laptop, 1);
        pedido.agregarDetalle(mouse, 2);
        pedido.mostrarResumen();

        // TODO 5: Agregar un tercer producto (por ejemplo teclado o mochila) al pedido,
        // mostrar el resumen actualizado, luego llamar a pedido.cancelarPedido() y
        // demostrar en consola que 'laptop' y 'mouse' siguen existiendo en el catalogo.
        Producto teclado = new Producto("P-03", "Teclado Mecanico", 45.00);
pedido.agregarDetalle(teclado, 1);

System.out.println("\n--- RESUMEN ACTUALIZADO ---");
pedido.mostrarResumen();

System.out.println("\n--- CANCELANDO PEDIDO ---");
pedido.cancelarPedido();
pedido.mostrarResumen();

System.out.println("\n--- VERIFICANDO QUE LOS PRODUCTOS SOBREVIVEN ---");
System.out.println("Producto aún existe en catálogo: " + laptop.getNombre() + " - $" + laptop.getPrecio());
System.out.println("Producto aún existe en catálogo: " + mouse.getNombre() + " - $" + mouse.getPrecio());
System.out.println("Producto aún existe en catálogo: " + teclado.getNombre() + " - $" + teclado.getPrecio());
    }
}
