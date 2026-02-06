public class ModuloProfesorCursos {

    public static void menuCursos() {
        int op = 0;
        do {
            System.out.println("\n--- MENÚ DE CURSOS ---");
            System.out.println("1. Ver Cursos (Detallado)");
            System.out.println("2. Crear Nuevo Curso");
            System.out.println("3. Volver");
            System.out.print("Opción: ");
            op = DatosGlobales.sc.nextInt();
            switch (op) {
                case 1: listarCursos(); break;
                case 2: crearCurso(); break;
            }
        } while (op != 3);
    }

    public static void listarCursos() {
        System.out.println("\n===== LISTA DE CURSOS =====");
        for (int i = 0; i < DatosGlobales.cantidadCursos; i++) {
            System.out.println("CÓDIGO: " + DatosGlobales.cursoCodigos[i]);
            System.out.println("NOMBRE: " + DatosGlobales.cursoNombres[i]);
            System.out.println("DESCRIPCIÓN: " + DatosGlobales.cursoDesc[i]);
            System.out.println("PRECIO: $" + DatosGlobales.cursoPrecios[i]);
            System.out.println("CUPOS: " + DatosGlobales.cursoCupos[i]);
            System.out.println("FECHAS: " + DatosGlobales.cursoFechaInicio[i] + " a " + DatosGlobales.cursoFechaFin[i]);
            System.out.println("---------------------------");
        }
    }

    public static void crearCurso() {
        if (DatosGlobales.cantidadCursos >= 20) return;
        System.out.println("\n--- CREANDO NUEVO CURSO ---");
        DatosGlobales.sc.nextLine();
        System.out.print("Nombre: "); DatosGlobales.cursoNombres[DatosGlobales.cantidadCursos] = DatosGlobales.sc.nextLine();
        System.out.print("Descripción: "); DatosGlobales.cursoDesc[DatosGlobales.cantidadCursos] = DatosGlobales.sc.nextLine();
        System.out.print("Código: "); DatosGlobales.cursoCodigos[DatosGlobales.cantidadCursos] = DatosGlobales.sc.next();
        System.out.print("Precio: "); DatosGlobales.cursoPrecios[DatosGlobales.cantidadCursos] = DatosGlobales.sc.nextDouble();
        System.out.print("Cupos: "); DatosGlobales.cursoCupos[DatosGlobales.cantidadCursos] = DatosGlobales.sc.nextInt();
        System.out.print("Fecha Inicio: "); DatosGlobales.cursoFechaInicio[DatosGlobales.cantidadCursos] = DatosGlobales.sc.next();
        System.out.print("Fecha Fin: "); DatosGlobales.cursoFechaFin[DatosGlobales.cantidadCursos] = DatosGlobales.sc.next();
        DatosGlobales.cantidadCursos++;
        System.out.println("Curso creado.");
    }

    public static void listarEstudiantes() {
        System.out.println("\n===== ESTUDIANTES EN EL SISTEMA =====");
        for (int i = 0; i < DatosGlobales.cantidadEstudiantes; i++) {
            System.out.println("- " + DatosGlobales.estNombres[i] + " (Cédula: " + DatosGlobales.estCedulas[i] + ")");
        }
    }
}