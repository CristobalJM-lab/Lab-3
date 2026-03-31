import java.util.Scanner;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;

public class DemoVeterinaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<PacienteMascota> listaAnimales = new ArrayList<>();

        // Configuración de fechas para 2026
        int anioCampana = 2026;
        LocalDate fechaCaninos = LocalDate.of(anioCampana, Month.APRIL, 15);
        LocalDate fechaFelinos = LocalDate.of(anioCampana, Month.MAY, 10);
        LocalDate fechaExoticos = LocalDate.of(anioCampana, Month.JUNE, 5);

        Especie[] especies = Especie.values();
        LocalDate[] fechas = {fechaCaninos, fechaFelinos, fechaExoticos};

        System.out.println("--- Registro de Animales ---");

        for (int i = 0; i < especies.length; i++) {
            System.out.println("\nIngrese datos para la especie: " + especies[i]);

            System.out.print("Nombre del dueño: ");
            String dueno = sc.next();

            System.out.print("Nombre de la mascota: ");
            String mascota = sc.next();

            System.out.print("Peso (Kg): ");
            int peso = sc.nextInt();

            // Guardar en la lista
            listaAnimales.add(new PacienteMascota(peso, mascota, dueno, fechas[i], especies[i]));
        }

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENÚ VETERINARIA ---");
            System.out.println("1.- Listar Pacientes");
            System.out.println("2.- Días Para Vacuna");
            System.out.println("3.- Actualizar Red a 'Letirinaria'");
            System.out.println("4.- Salir");
            System.out.print("Seleccione una opción: ");
            int op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.println("\n--- Lista de Pacientes ---");
                    for (PacienteMascota p : listaAnimales) {
                        System.out.println(p.toString());
                    }
                    break;
                case 2:
                    System.out.println("\n--- Días restantes para vacunación ---");
                    for (PacienteMascota p : listaAnimales) {
                        System.out.println("A " + p.toString().split("Mascota: ")[1].split(" \\|")[0] +
                                " le faltan " + p.diasParaVacuna() + " días.");
                    }
                    break;
                case 3:
                    PacienteMascota.actualizarNombreRed("Letirinaria");
                    System.out.println("Nombre de la red actualizado globalmente.");
                    break;
                case 4:
                    System.out.println("Saliendo del sistema");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }
}