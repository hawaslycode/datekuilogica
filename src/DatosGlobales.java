import java.util.Scanner;
public class DatosGlobales {
    public static Scanner sc = new Scanner(System.in);

    // --- PROFESORES ---
    public static String[] profesUsuarios = {"profe1", "admin"};
    public static String[] profesClaves = {"1234", "admin"};

    // --- ESTUDIANTES ---
    public static String[] estNombres = new String[100];
    public static String[] estCedulas = new String[100];
    public static String[] estCiudades = new String[100];
    public static int[] estCreditos = new int[100];
    public static int cantidadEstudiantes = 0;
    public static int estudianteLogueadoIndex = -1;

    // --- INSCRIPCIONES (3 espacios para cursos y 3 para materias) ---
    public static String[] estCurso1 = new String[100];
    public static String[] estCurso2 = new String[100];
    public static String[] estCurso3 = new String[100];
    public static String[] estMat1 = new String[100];
    public static String[] estMat2 = new String[100];
    public static String[] estMat3 = new String[100];

    // --- CURSOS ---
    public static String[] cursoNombres = new String[20];
    public static String[] cursoDesc = new String[20];
    public static double[] cursoPrecios = new double[20];
    public static int[] cursoCupos = new int[20];
    public static String[] cursoCodigos = new String[20];
    public static String[] cursoFechaInicio = new String[20];
    public static String[] cursoFechaFin = new String[20];
    public static int cantidadCursos = 0;

    // --- MATERIAS ---
    public static String[] materiaNombres = new String[20];
    public static String[] materiaDesc = new String[20];
    public static double[] materiaPrecios = new double[20];
    public static int[] materiaCupos = new int[20];
    public static String[] materiaCodigos = new String[20];
    public static String[] materiaFechaInicio = new String[20];
    public static String[] materiaFechaFin = new String[20];
    public static int cantidadMaterias = 0;

    public static void inicializarDatos() {
        // Cursos Iniciales
        crearCursoFicticio("SQL Server Management", "Bases de datos para integrar a proyectos escalados ", 20000, 3, "CUR01", "2025-11-19", "2026-02-06");
        crearCursoFicticio("Java 1", "Uso de variables y fundamentos de java", 10000, 2, "CUR02", "2025-11-19", "2026-02-06");
        crearCursoFicticio("HTML Y CSS", "Desarrollo web para principiantes", 50000, 2, "CUR03", "2025-11-19", "2026-02-06");

        // Materias Iniciales
        crearMateriaFicticia("Introduccion", "Fundamentos HTML, CSS, TAILWIND y uso de GIT", 40, "MAT01", "2025-11-19", "2026-02-06");
        crearMateriaFicticia("Logica", "Algoritmos y uso de Java", 25, "MAT02", "2025-11-19", "2026-02-06");
        crearMateriaFicticia("Bases de Datos", "Herramientas para desarrollar y crear bases de datos", 30, "MAT03", "2025-11-19", "2026-02-06");
    }

    private static void crearCursoFicticio(String n, String d, double p, int c, String cod, String fi, String ff) {
        cursoNombres[cantidadCursos] = n; cursoDesc[cantidadCursos] = d;
        cursoPrecios[cantidadCursos] = p; cursoCupos[cantidadCursos] = c;
        cursoCodigos[cantidadCursos] = cod; cursoFechaInicio[cantidadCursos] = fi;
        cursoFechaFin[cantidadCursos] = ff;
        cantidadCursos++;
    }

    private static void crearMateriaFicticia(String n, String d, int c, String cod, String fi, String ff) {
        materiaNombres[cantidadMaterias] = n; materiaDesc[cantidadMaterias] = d;
        materiaCupos[cantidadMaterias] = c; materiaCodigos[cantidadMaterias] = cod;
        materiaFechaInicio[cantidadMaterias] = fi; materiaFechaFin[cantidadMaterias] = ff;
        cantidadMaterias++;
    }
}