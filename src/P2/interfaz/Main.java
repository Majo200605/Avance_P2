package P2.interfaz;

import P2.modelo.*;
import P2.negocio.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AnalisisMediciones analisis = new AnalisisMediciones();
        ConsultarDatos consulta = new ConsultarDatos();

        boolean salir = false;

        while (!salir) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Agregar motor");
            System.out.println("2. Analizar motor");
            System.out.println("3. Consultar datos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            String entrada = sc.nextLine();

            if (entrada.isEmpty()) {
                System.out.println("⚠ Ingrese una opción válida.");
                continue;
            }

            int op;
            try {
                op = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("⚠ Debe ingresar un número.");
                continue;
            }

            switch (op) {

                case 1:
                    Motor m = crearMotor(sc);
                    if (m != null) {
                        analisis.agregarMotor(m);
                        System.out.println("Motor agregado.");
                    }
                    break;

                case 2:
                    analisis.analizarMotor();

                    // GUARDAR ANALISIS
                    consulta.guardarAnalisis(
                            analisis.getUltimoMotorAnalizado(),
                            analisis.getEstado(),
                            analisis.getAlertas(),
                            analisis.getSugerencias()
                    );
                    break;

                case 3:
                    System.out.println("1. Buscar por código");
                    System.out.println("2. Mostrar todos");
                    int opc = Integer.parseInt(sc.nextLine());

                    if (opc == 1) {
                        System.out.print("Código: ");
                        String cod = sc.nextLine();
                        consulta.buscarPorId(cod);
                    } else {
                        consulta.mostrarTodos();
                    }
                    break;

                case 4:
                    salir = true;
                    break;
            }
        }
    }

    private static Motor crearMotor(Scanner sc) {

        System.out.println("\n¿Qué tipo de motor desea agregar?");
        System.out.println("1. DC");
        System.out.println("2. Trifásico");
        System.out.println("3. AC 110V");
        System.out.print("Seleccione una opción: ");

        int tipo = Integer.parseInt(sc.nextLine());

        System.out.print("Código: ");
        String codigo = sc.nextLine();

        System.out.print("Ubicación: ");
        String ubicacion = sc.nextLine();

        System.out.print("Potencia: ");
        double p = Double.parseDouble(sc.nextLine());

        System.out.print("Corriente: ");
        double c = Double.parseDouble(sc.nextLine());

        System.out.print("Voltaje: ");
        double v = Double.parseDouble(sc.nextLine());

        switch (tipo) {

            case 1:
                System.out.print("Escobillas (true/false): ");
                boolean e = Boolean.parseBoolean(sc.nextLine());
                return new MotorDC(codigo, "DC", p, c, v, ubicacion, e);

            case 2:
                System.out.print("Conexión (Estrella/Delta): ");
                String con = sc.nextLine();
                return new MotorTrifasico(codigo, "Trifasico", p, c, v, ubicacion, con);

            case 3:
                System.out.print("Frecuencia: ");
                double f = Double.parseDouble(sc.nextLine());

                System.out.print("FP: ");
                double fp = Double.parseDouble(sc.nextLine());

                return new MotorAC110V(codigo, "AC", p, c, v, ubicacion, f, fp);

            default:
                return null;
        }
    }
}