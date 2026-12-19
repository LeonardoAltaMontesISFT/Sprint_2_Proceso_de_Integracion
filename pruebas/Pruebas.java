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
        System.out.printf("casos=%d fallos=%d%n", casos, fallos);
        if (fallos > 0) System.exit(1);
    }
}
