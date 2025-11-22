
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<EmpleadoTiempocompleto> listaTiempoCompleto = new ArrayList<>();
        ArrayList<EmpleadoMedioTiempo> listaMedioTiempo = new ArrayList<>();

        int opcion;

        do {
            System.out.println("MENÚ DE EMPLEADOS: ");
            System.out.println("1. Registrar empleado tiempo completo: ");
            System.out.println("2. Registrar empleado medio tiempo: ");
            System.out.println("3. Mostrar empleados registrados: ");
            System.out.println("0. Salir: ");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Registrar Empleado Tiempo Completo: ");
                    System.out.print("Nombre: ");
                    String nombreTC = scanner.nextLine();

                    System.out.print("Salario base: ");
                    int salarioTC = scanner.nextInt();

                    System.out.print("Bono: ");
                    int bono = scanner.nextInt();

                    listaTiempoCompleto.add(new EmpleadoTiempocompleto(nombreTC, salarioTC, bono));
                    System.out.println("Empleado registrado correctamente.");
                    break;


                case 2:
                    System.out.println("Registrar Empleado Medio Tiempo: ");
                    System.out.print("Nombre: ");
                    String nombreMT = scanner.nextLine();

                    System.out.print("Salario base: ");
                    int salarioMT = scanner.nextInt();

                    System.out.print("Horas trabajadas: ");
                    int horas = scanner.nextInt();

                    System.out.print("Valor por hora: ");
                    int valorHora = scanner.nextInt();

                    listaMedioTiempo.add(new EmpleadoMedioTiempo(nombreMT, salarioMT, horas, valorHora));
                    System.out.println("Empleado registrado correctamente.");
                    break;


                case 3:
                    System.out.println("Lista de Empleados: ");

                    System.out.println("Tiempo Completo: ");
                    for (EmpleadoTiempocompleto emp : listaTiempoCompleto) {
                        System.out.println("Nombre: " + emp.getNombre());
                        System.out.println("Salario base: " + emp.getSalarioBase());
                        System.out.println("Bono: " + emp.getBono());
                        System.out.println("Salario total: " + emp.calcularSalarioTotal());
                        System.out.println("");
                    }

                    System.out.println("Medio Tiempo:: ");
                    for (EmpleadoMedioTiempo emp : listaMedioTiempo) {
                        System.out.println("Nombre: " + emp.getNombre());
                        System.out.println("Salario base: " + emp.getSalarioBase());
                        System.out.println("Horas trabajadas: " + emp.getHorasTrabajadas());
                        System.out.println("Valor hora: " + emp.getValorHora());
                        System.out.println("Salario total: " + emp.calcularSalarioTotal());
                        System.out.println("------------------------");
                    }
                    break;


                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida, intente nuevamente.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}