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
        crearCursoFicticio("Java Basico", "Fundamentos", 0, 30, "CUR01", "2026-02-01", "2026-03-01");
        crearCursoFicticio("Logica", "Algoritmos", 10000, 20, "CUR02", "2026-02-05", "2026-03-05");
        crearCursoFicticio("IntelliJ", "Herramientas", 50000, 15, "CUR03", "2026-02-10", "2026-02-20");

        // Materias Iniciales
        crearMateriaFicticia("Matematicas", "Calculo I", 0, 40, "MAT01", "2026-02-01", "2026-06-01");
        crearMateriaFicticia("Programacion", "Estructuras", 0, 25, "MAT02", "2026-02-01", "2026-06-01");
        crearMateriaFicticia("Bases de Datos", "SQL", 0, 30, "MAT03", "2026-02-01", "2026-06-01");
    }

    private static void crearCursoFicticio(String n, String d, double p, int c, String cod, String fi, String ff) {
        cursoNombres[cantidadCursos] = n; cursoDesc[cantidadCursos] = d;
        cursoPrecios[cantidadCursos] = p; cursoCupos[cantidadCursos] = c;
        cursoCodigos[cantidadCursos] = cod; cursoFechaInicio[cantidadCursos] = fi;
        cursoFechaFin[cantidadCursos] = ff;
        cantidadCursos++;
    }

    private static void crearMateriaFicticia(String n, String d, double p, int c, String cod, String fi, String ff) {
        materiaNombres[cantidadMaterias] = n; materiaDesc[cantidadMaterias] = d;
        materiaPrecios[cantidadMaterias] = p; materiaCupos[cantidadMaterias] = c;
        materiaCodigos[cantidadMaterias] = cod; materiaFechaInicio[cantidadMaterias] = fi;
        materiaFechaFin[cantidadMaterias] = ff;
        cantidadMaterias++;
    }
}