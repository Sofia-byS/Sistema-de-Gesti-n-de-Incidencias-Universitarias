public class RegistroIncidencias {
    private final Atendible[] incidencias;
    private int cantidad;

    public RegistroIncidencias() {
        incidencias = new Atendible[100];
        cantidad = 0;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Atendible getIncidencia(int i) {
        if (i < 0 || i >= cantidad) {
            throw new IllegalArgumentException("Incidencia inexistente.");
        }
        return incidencias[i];
    }

    public void registrar(Atendible incidencia) {
        if (cantidad == incidencias.length) {
            throw new IllegalArgumentException("Registro lleno.");
        }
        if (incidencia == null || incidencia.getDatos().getCodigo() != cantidad + 1) {
            throw new IllegalArgumentException("Codigo de incidencia invalido.");
        }
        incidencias[cantidad] = incidencia;
        cantidad++;
    }

    public int contarActivas() {
        int i, activas;

        activas = 0;
        for (i = 0; i < cantidad; i++) {
            if (!incidencias[i].getDatos().estaCompletada()) {
                activas++;
            }
        }
        return activas;
    }

    public double calcularCostoTotal() {
        double total;
        int i;

        total = 0;
        for (i = 0; i < cantidad; i++) {
            if (!incidencias[i].getDatos().estaCompletada()
                    && incidencias[i].getDatos().estaEvaluada()) {
                total = total + incidencias[i].calcularCostoAtencion();
            }
        }
        return total;
    }
}
