public final class Envios {
    private Envios() {}
    private static int calcularTarifa(int gramos, boolean recoge){
	if (gramos <= 0) throw new IllegalArgumentException("gramos");
	if (recoge) return 0;
	return gramos <= 500 ? 4900 : 7900;
    }	 
        public static int cotizar(int gramos, boolean recoge) {
        return calcularTarifa(gramos, recoge);
    }

    public static int total(int subtotal, int gramos, boolean recoge) {
        if (subtotal < 0) throw new IllegalArgumentException("subtotal");

        return subtotal + calcularTarifa(gramos, recoge);
    }
}
