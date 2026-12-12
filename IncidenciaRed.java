public class IncidenciaRed extends IncidenciaTecnica {
    private double metros, precioMetro;

    public IncidenciaRed(DatosIncidencia datos) {
        super(datos);
        metros = 0;
        precioMetro = 0;
    }

    public void establecerCostos(double manoObra, double metros, double precioMetro) {
        if (!Double.isFinite(metros) || !Double.isFinite(precioMetro)
                || metros < 0 || precioMetro < 0
                || !Double.isFinite(manoObra + metros * precioMetro)) {
            throw new IllegalArgumentException("Datos de cableado invalidos.");
        }
        establecerManoObra(manoObra);
        this.metros = metros;
        this.precioMetro = precioMetro;
    }

    @Override
    public String obtenerTipo() {
        return "Red";
    }

    @Override
    public double calcularCostoAtencion() {
        double costo;

        costo = getManoObra() + metros * precioMetro;
        return costo;
    }
}
