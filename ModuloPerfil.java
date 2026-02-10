public class ModuloPerfil {

    public static void verMiPerfil() {
        int i = DatosGlobales.estudianteLogueadoIndex;
        System.out.println("\n==================================");
        System.out.println("       PERFIL DEL ESTUDIANTE      ");
        System.out.println("==================================");
        System.out.println("NOMBRE: " + DatosGlobales.estNombres[i]);
        System.out.println("CÉDULA: " + DatosGlobales.estCedulas[i]);
        System.out.println("CIUDAD: " + DatosGlobales.estCiudades[i]);
        System.out.println("CRÉDITOS ACUMULADOS: " + DatosGlobales.estCreditos[i]);
        System.out.println("----------------------------------");
        System.out.println("CURSOS INSCRITOS:");
        if (DatosGlobales.estCurso1[i] != null) System.out.println("- " + DatosGlobales.estCurso1[i]);
        if (DatosGlobales.estCurso2[i] != null) System.out.println("- " + DatosGlobales.estCurso2[i]);
        if (DatosGlobales.estCurso3[i] != null) System.out.println("- " + DatosGlobales.estCurso3[i]);
        System.out.println("\nMATERIAS INSCRITAS:");
        if (DatosGlobales.estMat1[i] != null) System.out.println("- " + DatosGlobales.estMat1[i]);
        if (DatosGlobales.estMat2[i] != null) System.out.println("- " + DatosGlobales.estMat2[i]);
        if (DatosGlobales.estMat3[i] != null) System.out.println("- " + DatosGlobales.estMat3[i]);
        System.out.println("==================================");
    }

    public static void verPerfilProfesor() {
        System.out.println("\n==================================");
        System.out.println("       PERFIL DEL PROFESOR        ");
        System.out.println("==================================");
        System.out.println("Cursos creados: " + DatosGlobales.cantidadCursos);
        System.out.println("Materias creadas: " + DatosGlobales.cantidadMaterias);
        System.out.println("----------------------------------");
        System.out.println("LISTADO DE MATERIAS QUE IMPARTE:");
        for (int j = 0; j < DatosGlobales.cantidadMaterias; j++) {
            System.out.println("- " + DatosGlobales.materiaNombres[j]);
        }
        System.out.println("==================================");
    }
}