import java.time.LocalDate;

public class Pedido {

    private Proveedor proveedor;
    private int cantidadPedida;
    private LocalDate fechaPedido;

    private int cantidadRecibida;
    private LocalDate fechaLlegada;

    public Pedido(Proveedor proveedor, int cantidadPedida) {
        this.proveedor = proveedor;
        this.cantidadPedida = cantidadPedida;
        this.fechaPedido = LocalDate.now();
    }

    public void registrarLlegada(int cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
        this.fechaLlegada = LocalDate.now();
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public int getCantidadPedida() {
        return cantidadPedida;
    }

    public int getCantidadRecibida() {
        return cantidadRecibida;
    }

    public LocalDate getFechaPedido() {
        return fechaPedido;
    }

    public LocalDate getFechaLlegada() {
        return fechaLlegada;
    }

    @Override
    public String toString() {
        return "Pedido a " + proveedor.getNombre() +
                " | Pedido: " + cantidadPedida +
                " | Recibido: " + cantidadRecibida;
    }
}