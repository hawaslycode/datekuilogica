public class ModuloProfesorMaterias {

    public static void menuMaterias() {
        int op = 0;
        do {
            System.out.println("\n--- MENÚ DE MATERIAS ---");
            System.out.println("1. Ver Materias (Detallado)");
            System.out.println("2. Crear Nueva Materia");
            System.out.println("3. Volver");
            System.out.print("Opción: ");
            op = DatosGlobales.sc.nextInt();
            switch (op) {
                case 1: listarMaterias(); break;
                case 2: crearMateria(); break;
            }
        } while (op != 3);
    }

    public static void listarMaterias() {
        System.out.println("\n===== LISTA DE MATERIAS =====");
        for (int i = 0; i < DatosGlobales.cantidadMaterias; i++) {
            System.out.println("CÓDIGO: " + DatosGlobales.materiaCodigos[i]);
            System.out.println("NOMBRE: " + DatosGlobales.materiaNombres[i]);
            System.out.println("DESCRIPCIÓN: " + DatosGlobales.materiaDesc[i]);
            System.out.println("PRECIO: $" + DatosGlobales.materiaPrecios[i]);
            System.out.println("CUPOS: " + DatosGlobales.materiaCupos[i]);
            System.out.println("FECHAS: " + DatosGlobales.materiaFechaInicio[i] + " a " + DatosGlobales.materiaFechaFin[i]);
            System.out.println("---------------------------");
        }
    }

    public static void crearMateria() {
        if (DatosGlobales.cantidadMaterias >= 20) return;
        System.out.println("\n--- CREANDO NUEVA MATERIA ---");
        DatosGlobales.sc.nextLine();
        System.out.print("Nombre: "); DatosGlobales.materiaNombres[DatosGlobales.cantidadMaterias] = DatosGlobales.sc.nextLine();
        System.out.print("Descripción: "); DatosGlobales.materiaDesc[DatosGlobales.cantidadMaterias] = DatosGlobales.sc.nextLine();
        System.out.print("Código: "); DatosGlobales.materiaCodigos[DatosGlobales.cantidadMaterias] = DatosGlobales.sc.next();
        System.out.print("Precio: "); DatosGlobales.materiaPrecios[DatosGlobales.cantidadMaterias] = DatosGlobales.sc.nextDouble();
        System.out.print("Cupos: "); DatosGlobales.materiaCupos[DatosGlobales.cantidadMaterias] = DatosGlobales.sc.nextInt();
        System.out.print("Fecha Inicio: "); DatosGlobales.materiaFechaInicio[DatosGlobales.cantidadMaterias] = DatosGlobales.sc.next();
        System.out.print("Fecha Fin: "); DatosGlobales.materiaFechaFin[DatosGlobales.cantidadMaterias] = DatosGlobales.sc.next();
        DatosGlobales.cantidadMaterias++;
        System.out.println("Materia creada.");
    }
}