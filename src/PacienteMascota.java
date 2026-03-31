import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {
    private String nombreMascota;
    private Especie especie;
    private int pesoIdeal;
    private String nombreDueno;
    private LocalDate fechaProximaVacuna;
    // Atributo estático
    private static String nombreRedVeterinaria = "VetPlus";

    // Constructor corregido con tipos de datos correctos
    public PacienteMascota(int pesoIdeal, String nombreMascota, String nombreDueno, LocalDate fechaProximaVacuna, Especie especie) {
        this.pesoIdeal = pesoIdeal;
        this.nombreMascota = nombreMascota;
        this.nombreDueno = nombreDueno;
        this.fechaProximaVacuna = fechaProximaVacuna;
        this.especie = especie;
    }

    public int diasParaVacuna() {
        // Calcula la diferencia entre hoy y la fecha de la vacuna
        long dias = ChronoUnit.DAYS.between(LocalDate.now(), this.fechaProximaVacuna);
        return (int) dias;
    }

    public static void actualizarNombreRed(String nuevoNombre) {
        nombreRedVeterinaria = nuevoNombre;
    }

    @Override
    public String toString() {
        return "[" + nombreRedVeterinaria + "] Mascota: " + nombreMascota +
                " | Especie: " + especie +
                " | Dueño: " + nombreDueno +
                " | Peso: " + pesoIdeal + "kg" +
                " | Próxima Vacuna: " + fechaProximaVacuna;
    }
}