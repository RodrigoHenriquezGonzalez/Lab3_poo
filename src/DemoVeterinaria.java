import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class DemoVeterinaria {
    public static void main(String[] args) {
        Scanner tcld = new Scanner(System.in);
        ArrayList<PacienteMascota> listaPacientes = new ArrayList<>();

        System.out.println("=== REGISTRO INICIAL DE PACIENTES ===");

        System.out.println("\n-- Ingrese datos del paciente CANINO --");
        System.out.print("Nombre de la mascota: ");
        String nomCanino = tcld.next();
        System.out.print("Peso ideal: ");
        double pesoCanino = tcld.nextDouble();
        System.out.print("Nombre del dueño: ");
        String duenoCanino = tcld.next();
        LocalDate fechaCanino = LocalDate.of(2026, 4, 15);
        listaPacientes.add(new PacienteMascota(nomCanino, pesoCanino, Especie.CANINO, duenoCanino, fechaCanino));

        // 2. Ingreso de paciente FELINO (Vacuna: 10 de mayo 2026)
        System.out.println("\n-- Ingrese datos del paciente FELINO --");
        System.out.print("Nombre de la mascota: ");
        String nomFelino = tcld.next();
        System.out.print("Peso ideal: ");
        double pesoFelino = tcld.nextDouble();
        System.out.print("Nombre del dueño: ");
        String duenoFelino = tcld.next();
        LocalDate fechaFelino = LocalDate.of(2026, 5, 10);
        listaPacientes.add(new PacienteMascota(nomFelino, pesoFelino, Especie.FELINO, duenoFelino, fechaFelino));

        // 3. Ingreso de paciente EXÓTICO (Vacuna: 5 de junio 2026)
        System.out.println("\n-- Ingrese datos del paciente EXÓTICO --");
        System.out.print("Nombre de la mascota: ");
        String nomExotico = tcld.next();
        System.out.print("Peso ideal: ");
        double pesoExotico = tcld.nextDouble();
        System.out.print("Nombre del dueño: ");
        String duenoExotico = tcld.next();
        LocalDate fechaExotico = LocalDate.of(2026, 6, 5);
        listaPacientes.add(new PacienteMascota(nomExotico, pesoExotico, Especie.EXOTICO, duenoExotico, fechaExotico));

        System.out.println("\n¡Registro inicial completado exitosamente!");

        // Menú Cíclico
        int opcion = 0;
        do {
            System.out.println("\n--- MENÚ VETERINARIO ---");
            System.out.println("1. ListarPacientes()");
            System.out.println("2. DiasParaVacuna()");
            System.out.println("3. ActualizarNombreRed()");
            System.out.println("4. Salir");
            System.out.print("Seleccione opción: ");

            // Lectura directa con nextInt()
            opcion = tcld.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- LISTADO DE PACIENTES ---");
                    for (PacienteMascota p : listaPacientes) {
                        System.out.println(p.toString());
                    }
                    break;
                case 2:
                    System.out.println("\n--- CÁLCULO DE FECHAS ---");
                    for (PacienteMascota p : listaPacientes) {
                        p.DiasParaVacuna();
                    }
                    break;
                case 3:
                    PacienteMascota.ActualizarNombreRed("Letirinaria");
                    System.out.println("Administración: Nombre corporativo cambiado a 'Letirinaria' exitosamente.");
                    break;
                case 4:
                    System.out.println("Cerrando sistema... ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 4);
    }
}