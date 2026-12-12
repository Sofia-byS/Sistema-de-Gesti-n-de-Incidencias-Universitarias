public class IncidenciaInfraestructura implements Atendible {
    private final DatosIncidencia datos;
    private double horas, tarifa;

    public IncidenciaInfraestructura(DatosIncidencia datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Datos de incidencia invalidos.");
        }
        this.datos = datos;
        horas = 0;
        tarifa = 0;
    }

    public void establecerCostos(double horas, double tarifa) {
        if (!Double.isFinite(horas) || !Double.isFinite(tarifa)
                || horas <= 0 || tarifa < 0 || !Double.isFinite(horas * tarifa)) {
            throw new IllegalArgumentException("Horas o tarifa invalidas.");
        }
        this.horas = horas;
        this.tarifa = tarifa;
    }

    @Override
    public DatosIncidencia getDatos() {
        return datos;
    }

    @Override
    public String obtenerTipo() {
        return "Infraestructura";
    }

    @Override
    public double calcularCostoAtencion() {
        double costo;

        costo = horas * tarifa;
        return costo;
    }
}
