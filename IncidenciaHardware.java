public class IncidenciaHardware extends IncidenciaTecnica {
    private double repuestos;

    public IncidenciaHardware(DatosIncidencia datos) {
        super(datos);
        repuestos = 0;
    }

    public void establecerCostos(double manoObra, double repuestos) {
        if (!Double.isFinite(repuestos) || repuestos < 0
                || !Double.isFinite(manoObra + repuestos)) {
            throw new IllegalArgumentException("Costo de repuestos invalido.");
        }
        establecerManoObra(manoObra);
        this.repuestos = repuestos;
    }

    @Override
    public String obtenerTipo() {
        return "Hardware";
    }

    @Override
    public double calcularCostoAtencion() {
        double costo;

        costo = getManoObra() + repuestos;
        return costo;
    }
}
