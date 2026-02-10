public class Main {
    public static void main(String[] args) {
        DatosGlobales.inicializarDatos();
        int op = 0;

        do {
            System.out.println("\n###############################");
            System.out.println("#          DATEKUI            #");
            System.out.println("###############################");
            System.out.println("1. Entrar como Profesor");
            System.out.println("2. Entrar como Estudiante");
            System.out.println("3. Salir");
            System.out.print("Seleccione: ");
            op = DatosGlobales.sc.nextInt();

            switch (op) {
                case 1:
                    if (ModuloAutenticacion.iniciarSesionProfesor()) {
                        menuProfe();
                    }
                    break;
                case 2:
                    menuAccesoEstudiante();
                    break;
            }
        } while (op != 3);
    }

    public static void menuProfe() {
        int opP = 0;
        do {
            System.out.println("\n--- PANEL PROFESOR ---");
            System.out.println("1. Gestionar Cursos");
            System.out.println("2. Gestionar Materias");
            System.out.println("3. Ver Mi Perfil");
            System.out.println("4. Ver Lista de Estudiantes");
            System.out.println("5. Salir");
            opP = DatosGlobales.sc.nextInt();
            switch (opP) {
                case 1: ModuloProfesorCursos.menuCursos(); break;
                case 2: ModuloProfesorMaterias.menuMaterias(); break;
                case 3: ModuloPerfil.verPerfilProfesor(); break;
                case 4: ModuloProfesorCursos.listarEstudiantes(); break;
            }
        } while (opP != 5);
    }

    public static void menuAccesoEstudiante() {
        int opE = 0;
        do {
            System.out.println("\n--- ACCESO ESTUDIANTE ---");
            System.out.println("1. Iniciar Sesión");
            System.out.println("2. Registrarse");
            System.out.println("3. Volver");
            opE = DatosGlobales.sc.nextInt();
            switch (opE) {
                case 1: if (ModuloAutenticacion.iniciarSesionEstudiante()) ModuloEstudiante.menuPrincipalEstudiante(); break;
                case 2: ModuloAutenticacion.registrarEstudiante(); break;
            }
        } while (opE != 3);
    }
}