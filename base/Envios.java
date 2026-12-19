public final class Envios {
    private Envios() {}

    public static int cotizar(int gramos, boolean recoge) {
        if (gramos <= 0) throw new IllegalArgumentException("gramos");
        if (recoge) return 0;
        return gramos <= 500 ? 4900 : 7900;
    }

    public static int total(int subtotal, int gramos, boolean recoge) {
        if (subtotal < 0) throw new IllegalArgumentException("subtotal");
        if (gramos <= 0) throw new IllegalArgumentException("gramos");
        int tarifa = recoge ? 0 : (gramos <= 500 ? 4900 : 7900);
        return subtotal + tarifa;
    }
}
