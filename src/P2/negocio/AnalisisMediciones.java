package P2.negocio;

import P2.modelo.Motor;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnalisisMediciones {

    private List<Motor> listaMotores;

    // ATRIBUTOS PARA GUARDAR RESULTADO
    private String estado;
    private List<String> alertas;
    private List<String> sugerencias;
    private Motor ultimoMotorAnalizado;

    public AnalisisMediciones() {
        listaMotores = new ArrayList<>();
    }

    public void agregarMotor(Motor motor) {
        listaMotores.add(motor);
    }

    public void mostrarMotores() {
        for (int i = 0; i < listaMotores.size(); i++) {
            System.out.println(i + ". " + listaMotores.get(i).mostrarInfo());
        }
    }

    public Motor seleccionarMotor(int indice) {
        if (indice >= 0 && indice < listaMotores.size()) {
            return listaMotores.get(indice);
        }
        return null;
    }

    public void analizarMotor() {
        Scanner sc = new Scanner(System.in);

        if (listaMotores.isEmpty()) {
            System.out.println("No hay motores registrados.");
            return;
        }

        mostrarMotores();
        System.out.print("Seleccione el motor: ");
        int opcion = sc.nextInt();

        Motor motor = seleccionarMotor(opcion);

        if (motor == null) {
            System.out.println("Motor no válido.");
            return;
        }

        ultimoMotorAnalizado = motor;

        System.out.print("Voltaje medido: ");
        double voltaje = sc.nextDouble();

        System.out.print("Corriente medida: ");
        double corriente = sc.nextDouble();

        System.out.print("Temperatura: ");
        double temperatura = sc.nextDouble();

        System.out.print("Aislamiento: ");
        double aislamiento = sc.nextDouble();

        alertas = new ArrayList<>();
        sugerencias = new ArrayList<>();

        boolean problema = false;

        double limite = motor.getCorrienteNominal() * 1.10;

        if (corriente > limite) {
            alertas.add("Corriente alta");
            sugerencias.add("Revisar sobrecarga");
            problema = true;
        }

        double potencia = voltaje * corriente;
        if (potencia > motor.getPotenciaNominal() * 1.10) {
            alertas.add("Potencia excesiva");
            sugerencias.add("Reducir carga");
            problema = true;
        }

        if (temperatura > 85) {
            alertas.add("Sobrecalentamiento");
            sugerencias.add("Revisar ventilación");
            problema = true;
        }

        if (aislamiento < 1000) {
            alertas.add("Aislamiento crítico");
            sugerencias.add("Rebobinar motor");
            problema = true;
        } else if (aislamiento < 2000) {
            alertas.add("Aislamiento bajo");
            sugerencias.add("Mantenimiento preventivo");
            problema = true;
        }

        estado = problema ? "Motor con fallas" : "Motor en buen estado";

        System.out.println("\nEstado: " + estado);
        for (int i = 0; i < alertas.size(); i++) {
            System.out.println("Alertas: " + alertas.get(i));
            System.out.println("Suegerencias y recomendaciones: " + sugerencias.get(i));
        }
    }

    // GETTERS
    public String getEstado() { return estado; }
    public List<String> getAlertas() { return alertas; }
    public List<String> getSugerencias() { return sugerencias; }
    public Motor getUltimoMotorAnalizado() { return ultimoMotorAnalizado; }
}
