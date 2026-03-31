import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {

    private String nombreMascota;
    Especie especie;
    private double pesoIdeal;
    private String nombreDueño;
    private LocalDate fechaProximaVacuna;

    private static String nombreRedVeterinaria = "VetPlus";

    public PacienteMascota(String nombreMascota, double pesoIdeal, Especie especie, String nombreDueño, LocalDate fechaProximaVacuna){

        this.nombreMascota = nombreMascota;
        this.pesoIdeal = pesoIdeal;
        this.especie = especie;
        this.nombreDueño = nombreDueño;
        this.fechaProximaVacuna = fechaProximaVacuna;

    }

    public void DiasParaVacuna() {
        LocalDate hoy = LocalDate.now();
        long dias = ChronoUnit.DAYS.between(hoy, fechaProximaVacuna);

        System.out.println("Días restantes para la vacuna de " + nombreMascota + ": " + dias + " días.");
    }

    public static void ActualizarNombreRed(String nuevoNombre) {
        nombreRedVeterinaria = nuevoNombre;
        System.out.println("SISTEMA: El nombre de la red ha sido actualizado a: " + nombreRedVeterinaria);
    }

    public static String getNombreRedVeterinaria() {
        return nombreRedVeterinaria;
    }

    @Override
    public String toString() {
        return "PacienteMascota{" +
                "nombreMascota='" + nombreMascota + '\'' +
                ", especie=" + especie +
                ", pesoIdeal=" + pesoIdeal +
                ", nombreDueño='" + nombreDueño + '\'' +
                ", fechaProximaVacuna=" + fechaProximaVacuna +
                '}';
    }
}
