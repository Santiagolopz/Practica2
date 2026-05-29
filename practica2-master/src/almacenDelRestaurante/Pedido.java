package almacenDelRestaurante;

public class Pedido {

    private Mercancia mercancia;
    private Proveedor proveedor;
    private int cantidadPedida;
    private String fechaPedido;

    public Pedido(Mercancia mercancia, Proveedor proveedor,
                  int cantidadPedida, String fechaPedido) {

        this.mercancia = mercancia;
        this.proveedor = proveedor;
        this.cantidadPedida = cantidadPedida;
        this.fechaPedido = fechaPedido;
    }

    public Mercancia getMercancia() {
        return mercancia;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public int getCantidadPedida() {
        return cantidadPedida;
    }

    public String getFechaPedido() {
        return fechaPedido;
    }
}
