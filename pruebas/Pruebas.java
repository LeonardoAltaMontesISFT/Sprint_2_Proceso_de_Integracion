import java.util.function.IntSupplier;

public class Pruebas {
    static int casos, fallos;

    static void caso(String id, String esperado, IntSupplier operacion) {
        String real;
        try {
            real = String.valueOf(operacion.getAsInt());
        } catch (RuntimeException e) {
            real = e.getClass().getSimpleName() + "/" + e.getMessage();
        }
        boolean ok = esperado.equals(real);
        casos++;
        if (!ok) fallos++;
        System.out.printf("%s | %s | %s | %s%n", id, esperado, real, ok ? "OK" : "FALLO");
    }

    public static void main(String[] args) {
        System.out.println("id | esperado | obtenido | estado");
        caso("T01", "4900", () -> Envios.cotizar(499, false));
        caso("T02", "4900", () -> Envios.cotizar(500, false));
        caso("T03", "7900", () -> Envios.cotizar(501, false));
        caso("T04", "0", () -> Envios.cotizar(501, true));
        // Completen T05 a T10 antes de comenzar las dos alternativas.
        caso("T05", "14900", () -> Envios.total(10000, 500, false));
        caso("T06", "17900", () -> Envios.total(10000, 501, false));
        caso("T07", "10000", () -> Envios.total(10000, 250, true));
        caso("T08", "IllegalArgumentException/gramos", () -> Envios.cotizar(0, true));
        caso("T09", "IllegalArgumentException/gramos", () -> Envios.total(1500, -1, false));
        caso("T10", "IllegalArgumentException/subtotal", () -> Envios.total(-1, 0, true));
        
        
        System.out.printf("casos=%d fallos=%d%n", casos, fallos);
        if (fallos > 0) System.exit(1);
    }
}
