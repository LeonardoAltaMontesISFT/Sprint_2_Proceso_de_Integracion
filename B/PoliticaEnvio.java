final class PoliticaEnvio {

    private PoliticaEnvio() {}

    static int calcularTarifa(int gramos, boolean recoge) {
        if (gramos <= 0) throw new IllegalArgumentException("gramos");
        if (recoge) return 0;
        return gramos <= 500 ? 4900 : 7900;
    }
}
