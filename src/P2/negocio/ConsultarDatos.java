package P2.negocio;

import P2.modelo.Motor;
import java.util.ArrayList;
import java.util.List;

public class ConsultarDatos {

    private List<Motor> motores;
    private List<String> estados;
    private List<List<String>> alertas;
    private List<List<String>> sugerencias;

    public ConsultarDatos() {
        motores = new ArrayList<>();
        estados = new ArrayList<>();
        alertas = new ArrayList<>();
        sugerencias = new ArrayList<>();
    }

    public void guardarAnalisis(Motor motor, String estado,
                                List<String> alertas,
                                List<String> sugerencias) {
        motores.add(motor);
        estados.add(estado);
        this.alertas.add(alertas);
        this.sugerencias.add(sugerencias);
    }

    public void buscarPorId(String codigo) {

        for (int i = 0; i < motores.size(); i++) {

            if (motores.get(i).getCodigo().equalsIgnoreCase(codigo)) {

                System.out.println("\nMotor encontrado:");
                System.out.println(motores.get(i).mostrarInfo());
                System.out.println("Estado: " + estados.get(i));

                for (int j = 0; j < alertas.get(i).size(); j++) {
                    System.out.println("Alertas: " + alertas.get(i).get(j));
                    System.out.println("Sugerencias y recomendaciones: " + sugerencias.get(i).get(j));
                }
                return;
            }
        }

        System.out.println("Motor no encontrado.");
    }

    public void mostrarTodos() {

        if (motores.isEmpty()) {
            System.out.println("No hay datos.");
            return;
        }

        for (int i = 0; i < motores.size(); i++) {
            System.out.println("\n----------------------");
            System.out.println(motores.get(i).mostrarInfo());
            System.out.println("Estado: " + estados.get(i));

            for (int j = 0; j < alertas.get(i).size(); j++) {
                System.out.println("Alertas: " + alertas.get(i).get(j));
                System.out.println("Suegerencias y recomendaciones: " + sugerencias.get(i).get(j));
            }
        }
    }
}