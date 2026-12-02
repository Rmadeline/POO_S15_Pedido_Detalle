import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Pedido {
    private String codigo;
    private String cliente;
    private List<DetallePedido> detalles;

    public Pedido(String codigo, String cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
    }

    public void agregarDetalle(Producto producto, int cantidad) {
        // TODO 2: Aplicar COMPOSICION creando internamente new DetallePedido(producto, cantidad)
        // y agregandolo a la lista 'detalles' (solo si cantidad > 0).
        // Referencia: Diapositiva 13 (Composicion en Pedido).
   if (cantidad > 0) {
    DetallePedido detalle = new DetallePedido(producto, cantidad);
    detalles.add(detalle);
}
}
    public double calcularTotal() {
        // TODO 3: Recorrer 'detalles', acumular detalle.calcularSubtotal() y retornar el total.
        // Referencia: Diapositiva 14 (Metodo calcularTotal).
   double total = 0.0;
for (DetallePedido d : detalles) {
    total += d.calcularSubtotal();
}
return total;
}

 public void cancelarPedido() {
        // TODO 4: Vaciar la lista 'detalles' con detalles.clear() e imprimir confirmacion
        // mostrando que los detalles dejaron de existir junto con el pedido.
        // Referencia: Diapositiva 14 (Ciclo de vida en composicion).
        detalles.clear();
        System.out.println("Pedido cancelado: Los detalles del pedido han sido eliminados.");
    }

    public void mostrarResumen() {
        System.out.println("Pedido " + codigo + " | Cliente: " + cliente + " | Items: " + detalles.size());
        for (DetallePedido d : detalles) {
            System.out.println(" - " + d.obtenerLinea());
        }
        System.out.println("Total a pagar: $" + String.format(Locale.US, "%.2f", calcularTotal()));
    }
}
