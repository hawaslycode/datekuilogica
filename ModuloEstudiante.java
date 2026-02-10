public class ModuloEstudiante {

    public static void menuPrincipalEstudiante() {
        int op = 0;
        int i = DatosGlobales.estudianteLogueadoIndex;
        do {
            System.out.println("\nBIENVENIDO ESTUDIANTE: " + DatosGlobales.estNombres[i]);
            System.out.println("1. Ver Cursos Disponibles");
            System.out.println("2. Ver Materias Disponibles");
            System.out.println("3. Inscribir Curso");
            System.out.println("4. Inscribir Materia");
            System.out.println("5. Eliminar Inscripción (Curso/Materia)");
            System.out.println("6. Ver Mi Perfil");
            System.out.println("7. Cerrar Sesión");
            System.out.print("Seleccione: ");
            op = DatosGlobales.sc.nextInt();

            switch (op) {
                case 1: ModuloProfesorCursos.listarCursos(); break;
                case 2: ModuloProfesorMaterias.listarMaterias(); break;
                case 3: inscribir(true); break;
                case 4: inscribir(false); break;
                case 5: eliminarDePerfil(); break;
                case 6: ModuloPerfil.verMiPerfil(); break;
            }
        } while (op != 7);
    }

    public static void inscribir(boolean esCurso) {
        if (esCurso) ModuloProfesorCursos.listarCursos(); else ModuloProfesorMaterias.listarMaterias();
        System.out.print("Ingrese el CÓDIGO para inscribir: ");
        String cod = DatosGlobales.sc.next();
        int id = DatosGlobales.estudianteLogueadoIndex;

        if (esCurso) {
            for (int k = 0; k < DatosGlobales.cantidadCursos; k++) {
                if (DatosGlobales.cursoCodigos[k].equals(cod) && DatosGlobales.cursoCupos[k] > 0) {
                    if (DatosGlobales.estCurso1[id] == null) DatosGlobales.estCurso1[id] = DatosGlobales.cursoNombres[k];
                    else if (DatosGlobales.estCurso2[id] == null) DatosGlobales.estCurso2[id] = DatosGlobales.cursoNombres[k];
                    else if (DatosGlobales.estCurso3[id] == null) DatosGlobales.estCurso3[id] = DatosGlobales.cursoNombres[k];
                    else { System.out.println("Límite alcanzado."); return; }
                    DatosGlobales.estCreditos[id] += (int) DatosGlobales.cursoPrecios[k];
                    DatosGlobales.cursoCupos[k]--; System.out.println("Curso Inscrito!"); return;
                }
            }
        } else {
            for (int k = 0; k < DatosGlobales.cantidadMaterias; k++) {
                if (DatosGlobales.materiaCodigos[k].equals(cod) && DatosGlobales.materiaCupos[k] > 0) {
                    if (DatosGlobales.estMat1[id] == null) DatosGlobales.estMat1[id] = DatosGlobales.materiaNombres[k];
                    else if (DatosGlobales.estMat2[id] == null) DatosGlobales.estMat2[id] = DatosGlobales.materiaNombres[k];
                    else if (DatosGlobales.estMat3[id] == null) DatosGlobales.estMat3[id] = DatosGlobales.materiaNombres[k];
                    else { System.out.println("Límite alcanzado."); return; }
                    DatosGlobales.estCreditos[id] += (int) DatosGlobales.materiaPrecios[k];
                    DatosGlobales.materiaCupos[k]--; System.out.println("Materia Inscrita!"); return;
                }
            }
        }
        System.out.println("Error: Código no válido o sin cupo.");
    }

    public static void eliminarDePerfil() {
        int id = DatosGlobales.estudianteLogueadoIndex;
        System.out.println("\n--- ELIMINAR MI INSCRIPCIÓN ---");
        System.out.println("1. Eliminar Curso");
        System.out.println("2. Eliminar Materia");
        int tipo = DatosGlobales.sc.nextInt();
        DatosGlobales.sc.nextLine();
        System.out.print("Ingrese el NOMBRE exacto de lo que desea eliminar: ");
        String nombre = DatosGlobales.sc.nextLine();

        if (tipo == 1) {
            boolean encontrado = false;
            if (nombre.equals(DatosGlobales.estCurso1[id])) { DatosGlobales.estCurso1[id] = null; encontrado = true; }
            else if (nombre.equals(DatosGlobales.estCurso2[id])) { DatosGlobales.estCurso2[id] = null; encontrado = true; }
            else if (nombre.equals(DatosGlobales.estCurso3[id])) { DatosGlobales.estCurso3[id] = null; encontrado = true; }

            if (encontrado) {
                for (int k = 0; k < DatosGlobales.cantidadCursos; k++) {
                    if (DatosGlobales.cursoNombres[k].equals(nombre)) {
                        DatosGlobales.estCreditos[id] -= (int) DatosGlobales.cursoPrecios[k];
                        DatosGlobales.cursoCupos[k]++;
                        System.out.println("Curso eliminado y créditos actualizados.");
                        return;
                    }
                }
            }
        } else if (tipo == 2) {
            boolean encontrado = false;
            if (nombre.equals(DatosGlobales.estMat1[id])) { DatosGlobales.estMat1[id] = null; encontrado = true; }
            else if (nombre.equals(DatosGlobales.estMat2[id])) { DatosGlobales.estMat2[id] = null; encontrado = true; }
            else if (nombre.equals(DatosGlobales.estMat3[id])) { DatosGlobales.estMat3[id] = null; encontrado = true; }

            if (encontrado) {
                for (int k = 0; k < DatosGlobales.cantidadMaterias; k++) {
                    if (DatosGlobales.materiaNombres[k].equals(nombre)) {
                        DatosGlobales.estCreditos[id] -= (int) DatosGlobales.materiaPrecios[k];
                        DatosGlobales.materiaCupos[k]++;
                        System.out.println("Materia eliminada y créditos actualizados.");
                        return;
                    }
                }
            }
        }
        System.out.println("No se encontró esa inscripción en tu perfil.");
    }
}