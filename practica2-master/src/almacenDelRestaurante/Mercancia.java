package almacenDelRestaurante;

public class Mercancia {

    private String nombre;
    private int existencia;
    private String fechaUltimaEntrada;
    private int puntoReorden;
    private int caducidadMinima;

    public Mercancia(String nombre, int existencia, String fechaUltimaEntrada,
                     int puntoReorden, int caducidadMinima) {

        this.nombre = nombre;
        this.existencia = existencia;
        this.fechaUltimaEntrada = fechaUltimaEntrada;
        this.puntoReorden = puntoReorden;
        this.caducidadMinima = caducidadMinima;
    }

    public void actualizarExistencia(int cantidad) {
        this.existencia += cantidad;
    }

    public boolean necesitaReorden() {
        return existencia <= puntoReorden;
    }

    public String getNombre() {
        return nombre;
    }

    public int getExistencia() {
        return existencia;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }

    public String getFechaUltimaEntrada() {
        return fechaUltimaEntrada;
    }

    public void setFechaUltimaEntrada(String fechaUltimaEntrada) {
        this.fechaUltimaEntrada = fechaUltimaEntrada;
    }

    public int getPuntoReorden() {
        return puntoReorden;
    }

    public void setPuntoReorden(int puntoReorden) {
        this.puntoReorden = puntoReorden;
    }

    public int getCaducidadMinima() {
        return caducidadMinima;
    }

    public void setCaducidadMinima(int caducidadMinima) {
        this.caducidadMinima = caducidadMinima;
    }
}