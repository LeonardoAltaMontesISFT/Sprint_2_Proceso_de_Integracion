public final class Envios {

    private Envios() {}

    public static int cotizar(int gramos, boolean recoge) {
        return PoliticaEnvio.calcularTarifa(gramos, recoge);
    }

    public static int total(int subtotal, int gramos, boolean recoge) {
        if (subtotal < 0) throw new IllegalArgumentException("subtotal");

        return subtotal + PoliticaEnvio.calcularTarifa(gramos, recoge);
    }
}
