public class DatosIncidencia {
    private final int codigo;
    private final String ambiente, descripcion;
    private int prioridad;
    private boolean completada;

    public DatosIncidencia(int codigo, String ambiente, String descripcion) {
        if (codigo <= 0 || ambiente == null || ambiente.trim().isEmpty()
                || descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("Datos de incidencia invalidos.");
        }
        this.codigo = codigo;
        this.ambiente = ambiente;
        this.descripcion = descripcion;
        prioridad = 0;
        completada = false;
    }

    public int getCodigo() {
        return codigo;
    }

    public boolean estaEvaluada() {
        return prioridad != 0;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public void completar() {
        completada = true;
    }

    public static void validarPrioridad(int prioridad)
            throws PrioridadInvalidaException {
        if (prioridad < 1 || prioridad > 3) {
            throw new PrioridadInvalidaException("La prioridad debe ser 1, 2 o 3.");
        }
    }

    public void establecerPrioridad(int prioridad)
            throws PrioridadInvalidaException {
        validarPrioridad(prioridad);
        this.prioridad = prioridad;
    }

    public String obtenerReporte() {
        String nivel, estado, reporte;

        nivel = "Sin asignar";
        estado = "Pendiente de evaluacion";
        if (estaEvaluada()) {
            estado = "Evaluada";
            switch (prioridad) {
                case 1: nivel = "Baja"; break;
                case 2: nivel = "Media"; break;
                case 3: nivel = "Alta"; break;
            }
        }
        if (estaCompletada()) {
            estado = "Completada";
        }
        reporte = "Codigo: " + codigo + " | " + ambiente + " | " + descripcion
                + " | Prioridad: " + nivel + " | " + estado;
        return reporte;
    }
}
