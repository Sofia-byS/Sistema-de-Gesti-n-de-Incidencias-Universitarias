import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Locale;

public class Aplicacion {
    public static void main(String[] args) {
        Aplicacion ap;

        ap = new Aplicacion();
        ap.iniciar();
    }

    public void iniciar() {
        Scanner tec;
        RegistroIncidencias registro;
        int usuario;

        tec = new Scanner(System.in);
        tec.useLocale(Locale.US);
        registro = new RegistroIncidencias();
        do {
            System.out.println("\nUNIVERSIDAD NACIONAL DE PIURA");
            System.out.println("FACULTAD DE INGENIERIA INDUSTRIAL");
            System.out.println("===== SISTEMA DE INCIDENCIAS =====");
            System.out.println("1. Estudiante");
            System.out.println("2. Encargado");
            System.out.println("0. Salir del programa");
            usuario = pedirOpcion(tec, "Tipo de usuario: ", 0, 2);
            if (usuario == 1) {
                menuEstudiante(tec, registro);
            } else if (usuario == 2) {
                menuEncargado(tec, registro);
            }
        } while (usuario != 0);
        tec.close();
    }

    public void menuEstudiante(Scanner tec, RegistroIncidencias registro) {
        int opcion;

        do {
            System.out.println("\n===== MENU ESTUDIANTE =====");
            System.out.println("1. Registrar incidencia");
            System.out.println("2. Mostrar incidencias");
            System.out.println("0. Salir al menu de usuarios");
            opcion = pedirOpcion(tec, "Opcion: ", 0, 2);
            switch (opcion) {
                case 1: registrar(tec, registro); break;
                case 2: mostrarIncidencias(registro, false); break;
            }
        } while (opcion != 0);
    }

    public void menuEncargado(Scanner tec, RegistroIncidencias registro) {
        int opcion;

        do {
            System.out.println("\n===== MENU ENCARGADO =====");
            System.out.println("1. Registrar incidencia");
            System.out.println("2. Establecer costo y prioridad");
            System.out.println("3. Mostrar incidencias y costos");
            System.out.println("4. Marcar incidencia como completada");
            System.out.println("0. Salir al menu de usuarios");
            opcion = pedirOpcion(tec, "Opcion: ", 0, 4);
            switch (opcion) {
                case 1: registrar(tec, registro); break;
                case 2: evaluarIncidencia(tec, registro); break;
                case 3: mostrarIncidencias(registro, true); break;
                case 4: completarIncidencia(tec, registro); break;
            }
        } while (opcion != 0);
    }

    public int pedirEntero(Scanner tec, String mensaje) {
        int valor;
        boolean valido;

        valor = 0;
        valido = false;
        do {
            try {
                System.out.print(mensaje);
                valor = tec.nextInt();
                tec.nextLine();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un numero entero valido.");
                tec.nextLine();
            }
        } while (!valido);
        return valor;
    }

    public int pedirOpcion(Scanner tec, String mensaje, int minimo, int maximo) {
        int opcion;

        do {
            opcion = pedirEntero(tec, mensaje);
            if (opcion < minimo || opcion > maximo) {
                System.out.println("Opcion invalida. Intente nuevamente.");
            }
        } while (opcion < minimo || opcion > maximo);
        return opcion;
    }

    public double pedirReal(Scanner tec, String mensaje, boolean positivo) {
        double valor;
        boolean valido;

        valor = 0;
        valido = false;
        do {
            try {
                System.out.print(mensaje);
                valor = tec.nextDouble();
                tec.nextLine();
                valido = Double.isFinite(valor) && valor >= 0
                        && (!positivo || valor > 0);
                if (!valido) {
                    System.out.println("Valor invalido. Intente nuevamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ingrese un numero valido.");
                tec.nextLine();
            }
        } while (!valido);
        return valor;
    }

    public String pedirTexto(Scanner tec, String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = tec.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El campo no puede estar vacio.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    public int seleccionarTipo(Scanner tec) {
        int tipo;

        System.out.println("\n1. Hardware");
        System.out.println("2. Red y conectividad");
        System.out.println("3. Infraestructura");
        tipo = pedirOpcion(tec, "Tipo de incidencia: ", 1, 3);
        return tipo;
    }

    public int pedirNumeroAmbiente(Scanner tec, String mensaje) {
        int numero;

        do {
            numero = pedirEntero(tec, mensaje);
            if (numero <= 0) {
                System.out.println("Ingrese un numero mayor que cero.");
            }
        } while (numero <= 0);
        return numero;
    }

    public String seleccionarAmbiente(Scanner tec) {
        int opcion;
        String ambiente;

        System.out.println("\n1. Aula");
        System.out.println("2. Laboratorio");
        System.out.println("3. Otro ambiente (pasillo, bano, escalera, etc.)");
        opcion = pedirOpcion(tec, "Tipo de ambiente: ", 1, 3);
        switch (opcion) {
            case 1:
                ambiente = "Aula " + pedirNumeroAmbiente(tec, "Numero de aula: ");
                break;
            case 2:
                ambiente = "Laboratorio " + pedirNumeroAmbiente(tec, "Numero de laboratorio: ");
                break;
            default:
                ambiente = "Otro - " + pedirTexto(tec, "Especifique el ambiente: ");
        }
        return ambiente;
    }

    public void registrar(Scanner tec, RegistroIncidencias registro) {
        int tipo, codigo;
        String ambiente, descripcion;
        DatosIncidencia datos;
        Atendible incidencia;

        try {
            tipo = seleccionarTipo(tec);
            ambiente = seleccionarAmbiente(tec);
            descripcion = pedirTexto(tec, "Descripcion del problema: ");
            codigo = registro.getCantidad() + 1;
            datos = new DatosIncidencia(codigo, ambiente, descripcion);
            incidencia = crearIncidencia(tipo, datos);
            registro.registrar(incidencia);
            System.out.println("Incidencia registrada con codigo " + codigo);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public Atendible crearIncidencia(int tipo, DatosIncidencia datos) {
        Atendible incidencia;

        switch (tipo) {
            case 1: incidencia = new IncidenciaHardware(datos); break;
            case 2: incidencia = new IncidenciaRed(datos); break;
            case 3: incidencia = new IncidenciaInfraestructura(datos); break;
            default: throw new IllegalArgumentException("Tipo invalido.");
        }
        return incidencia;
    }

    public int pedirPrioridad(Scanner tec) {
        int prioridad;
        boolean valido;

        valido = false;
        do {
            prioridad = pedirEntero(tec, "Prioridad (1 baja, 2 media, 3 alta): ");
            try {
                DatosIncidencia.validarPrioridad(prioridad);
                valido = true;
            } catch (PrioridadInvalidaException e) {
                System.out.println(e.getMessage());
            }
        } while (!valido);
        return prioridad;
    }

    public Atendible seleccionarIncidenciaActiva(Scanner tec,
            RegistroIncidencias registro) {
        int codigo;
        Atendible incidencia;

        incidencia = null;
        if (registro.contarActivas() == 0) {
            System.out.println("No hay incidencias activas.");
        } else {
            mostrarIncidencias(registro, true);
            do {
                codigo = pedirOpcion(tec, "Codigo de incidencia (0 cancelar): ",
                        0, registro.getCantidad());
                if (codigo != 0) {
                    incidencia = registro.getIncidencia(codigo - 1);
                    if (incidencia.getDatos().estaCompletada()) {
                        System.out.println("La incidencia ya esta completada. Elija otra.");
                        incidencia = null;
                    }
                }
            } while (codigo != 0 && incidencia == null);
        }
        return incidencia;
    }

    public void evaluarIncidencia(Scanner tec, RegistroIncidencias registro) {
        int prioridad;
        Atendible incidencia;
        boolean evaluada;

        incidencia = seleccionarIncidenciaActiva(tec, registro);
        if (incidencia != null) {
            prioridad = pedirPrioridad(tec);
            evaluada = false;
            do {
                try {
                    ingresarCostos(tec, incidencia);
                    incidencia.getDatos().establecerPrioridad(prioridad);
                    evaluada = true;
                    System.out.println("Costo y prioridad establecidos.");
                } catch (PrioridadInvalidaException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } while (!evaluada);
        }
    }

    public void completarIncidencia(Scanner tec, RegistroIncidencias registro) {
        Atendible incidencia;

        incidencia = seleccionarIncidenciaActiva(tec, registro);
        if (incidencia != null) {
            incidencia.getDatos().completar();
            System.out.println("Incidencia marcada como completada.");
        }
    }

    public void ingresarCostos(Scanner tec, Atendible incidencia) {
        double manoObra, repuestos, metros, precioMetro, horas, tarifa;

        if (incidencia instanceof IncidenciaHardware) {
            manoObra = pedirReal(tec, "Mano de obra (S/): ", false);
            repuestos = pedirReal(tec, "Repuestos (S/): ", false);
            ((IncidenciaHardware) incidencia).establecerCostos(manoObra, repuestos);
        } else if (incidencia instanceof IncidenciaRed) {
            manoObra = pedirReal(tec, "Mano de obra (S/): ", false);
            metros = pedirReal(tec, "Metros de cable: ", false);
            precioMetro = pedirReal(tec, "Precio por metro (S/): ", false);
            ((IncidenciaRed) incidencia).establecerCostos(manoObra, metros, precioMetro);
        } else if (incidencia instanceof IncidenciaInfraestructura) {
            horas = pedirReal(tec, "Horas de reparacion: ", true);
            tarifa = pedirReal(tec, "Tarifa por hora (S/): ", false);
            ((IncidenciaInfraestructura) incidencia).establecerCostos(horas, tarifa);
        } else {
            throw new IllegalArgumentException("Tipo de incidencia no reconocido.");
        }
    }

    public void mostrarIncidencias(RegistroIncidencias registro, boolean mostrarCosto) {
        int i;
        Atendible incidencia;

        if (registro.contarActivas() == 0) {
            System.out.println("No hay incidencias activas.");
        }
        for (i = 0; i < registro.getCantidad(); i++) {
            incidencia = registro.getIncidencia(i);
            if (!incidencia.getDatos().estaCompletada()) {
                System.out.println(incidencia.getDatos().obtenerReporte()
                        + " | Tipo: " + incidencia.obtenerTipo());
                if (mostrarCosto) {
                    if (incidencia.getDatos().estaEvaluada()) {
                        System.out.printf("Costo estimado: S/ %.2f%n",
                                incidencia.calcularCostoAtencion());
                    } else {
                        System.out.println("Costo: Por determinar");
                    }
                }
            }
        }
        if (mostrarCosto) {
            System.out.printf("Costo total estimado de incidencias activas: S/ %.2f%n",
                    registro.calcularCostoTotal());
        }
    }
}
