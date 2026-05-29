package almacenDelRestaurante;

public class Recepcion {

    private Pedido pedido;
    private int cantidadLlegada;
    private String fechaLlegada;

    public Recepcion(Pedido pedido, int cantidadLlegada, String fechaLlegada) {

        this.pedido = pedido;
        this.cantidadLlegada = cantidadLlegada;
        this.fechaLlegada = fechaLlegada;
    }

    public void actualizarInventario() {

        Mercancia mercancia = pedido.getMercancia();
        mercancia.actualizarExistencia(cantidadLlegada);
        mercancia.setFechaUltimaEntrada(fechaLlegada);
    }

    public int getCantidadLlegada() {
        return cantidadLlegada;
    }

    public String getFechaLlegada() {
        return fechaLlegada;
    }
}
