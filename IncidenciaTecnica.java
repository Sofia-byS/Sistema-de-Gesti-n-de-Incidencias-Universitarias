public abstract class IncidenciaTecnica implements Atendible {
    private final DatosIncidencia datos;
    private double manoObra;

    public IncidenciaTecnica(DatosIncidencia datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Datos de incidencia invalidos.");
        }
        this.datos = datos;
        manoObra = 0;
    }

    @Override
    public DatosIncidencia getDatos() {
        return datos;
    }

    protected void establecerManoObra(double manoObra) {
        if (!Double.isFinite(manoObra) || manoObra < 0) {
            throw new IllegalArgumentException("Mano de obra invalida.");
        }
        this.manoObra = manoObra;
    }

    public double getManoObra() {
        return manoObra;
    }

    @Override
    public abstract double calcularCostoAtencion();
}
