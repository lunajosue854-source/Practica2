import java.time.LocalDate;
import java.util.ArrayList;

public class Mercancia {

    private String nombre;
    private int existencia;
    private int puntoReorden;
    private LocalDate fechaUltimaEntrada;

    private ArrayList<Proveedor> proveedores;
    private ArrayList<Pedido> pedidos;

    public Mercancia(String nombre, int puntoReorden) {
        this.nombre = nombre;
        this.puntoReorden = puntoReorden;
        this.existencia = 0;
        this.proveedores = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public void agregarProveedor(Proveedor proveedor) {
        proveedores.add(proveedor);
    }

    public Pedido hacerPedido(Proveedor proveedor, int cantidad) {
        Pedido pedido = new Pedido(proveedor, cantidad);
        pedidos.add(pedido);
        return pedido;
    }

    public void recibirPedido(Pedido pedido, int cantidad) {
        pedido.registrarLlegada(cantidad);
        existencia += cantidad;
        fechaUltimaEntrada = LocalDate.now();
    }

    public boolean necesitaPedido() {
        return existencia <= puntoReorden;
    }

    public int getExistencia() {
        return existencia;
    }

    @Override
    public String toString() {
        return "Mercancia: " + nombre +
                " | Existencia actual: " + existencia;
    }
}