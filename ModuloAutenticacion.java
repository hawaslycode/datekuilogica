public class ModuloAutenticacion {

    public static boolean iniciarSesionProfesor() {
        System.out.println("\n--- LOGIN PROFESOR ---");
        System.out.print("Usuario: "); String u = DatosGlobales.sc.next();
        System.out.print("Contraseña: "); String p = DatosGlobales.sc.next();

        for (int i = 0; i < DatosGlobales.profesUsuarios.length; i++) {
            if (DatosGlobales.profesUsuarios[i].equals(u) && DatosGlobales.profesClaves[i].equals(p)) {
                return true;
            }
        }
        System.out.println("Error: Usuario o clave incorrectos.");
        return false;
    }

    public static void registrarEstudiante() {
        System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");
        DatosGlobales.sc.nextLine();
        System.out.print("Nombre completo: "); String nom = DatosGlobales.sc.nextLine();
        System.out.print("Ciudad: "); String ciu = DatosGlobales.sc.nextLine();
        System.out.print("Cédula (será tu usuario y clave): "); String ced = DatosGlobales.sc.next();

        int i = DatosGlobales.cantidadEstudiantes;
        DatosGlobales.estNombres[i] = nom;
        DatosGlobales.estCiudades[i] = ciu;
        DatosGlobales.estCedulas[i] = ced;
        DatosGlobales.estCreditos[i] = 0;
        DatosGlobales.cantidadEstudiantes++;
        System.out.println("¡Usuario creado con éxito! Vuelve al menú anterior para iniciar sesión.");
    }

    public static boolean iniciarSesionEstudiante() {
        System.out.println("\n--- LOGIN ESTUDIANTE ---");
        System.out.print("Cédula: "); String ced = DatosGlobales.sc.next();
        for (int i = 0; i < DatosGlobales.cantidadEstudiantes; i++) {
            if (DatosGlobales.estCedulas[i].equals(ced)) {
                DatosGlobales.estudianteLogueadoIndex = i;
                return true;
            }
        }
        System.out.println("Error: Cédula no encontrada.");
        return false;
    }
}