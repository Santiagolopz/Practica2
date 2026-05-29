package almacenDelRestaurante;

public class App {
    public static void main(String[] args) {

        Mercancia arroz = new Mercancia(
                "Arroz",
                20,
                "2026-03-01",
                10,
                30
        );

        Proveedor proveedor = new Proveedor(
                "Distribuidora Central",
                "2711234567",
                "Av. Principal 123"
        );

        Pedido pedido = new Pedido(
                arroz,
                proveedor,
                50,
                "2026-03-05"
        );

        Recepcion recepcion = new Recepcion(
                pedido,
                50,
                "2026-03-07"
        );

        recepcion.actualizarInventario();

        System.out.println("Mercancia: " + arroz.getNombre());
        System.out.println("Existencia actual: " + arroz.getExistencia());
        System.out.println("Fecha última entrada: " + arroz.getFechaUltimaEntrada());

        if (arroz.necesitaReorden()) {
            System.out.println("Se necesita hacer pedido nuevamente.");
        } else {
            System.out.println("Inventario suficiente.");
        }
    }
}
