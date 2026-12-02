public class DetallePedido {
    private Producto producto;
    private int cantidad;

    public DetallePedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        // TODO 1: Retornar producto.getPrecio() * cantidad.
        // Referencia: Diapositiva 12 (Clase DetallePedido).
  return producto.getPrecio() * cantidad;
    }

    public String obtenerLinea() {
        // TODO 1 (parte b): Retornar una linea clara con nombre del producto, cantidad y subtotal.
return cantidad + " unidades de " + producto.getNombre() + " (c/u $" + producto.getPrecio() + ") -> Subtotal: $" + calcularSubtotal();
    }
}
