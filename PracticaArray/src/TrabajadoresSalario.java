import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TrabajadoresSalario {
    public static void main(String[] args) {
        Map<String, Double> trabajadores = new HashMap<>();

        trabajadores.put("Marcela", 400.000);
        trabajadores.put("Zully", 200.000);
        trabajadores.put("Camilo", 800.000);
        trabajadores.put("Andres", 900.000);
        trabajadores.put("Jorge", 100.000);
        trabajadores.put("Andrea", 200.000);

        System.out.println("***Lista de trabajadores***");
        trabajadores.forEach((nombre, salario) -> {
            System.out.println("Nombre: " + nombre + " | Salario: " + salario);

        });
        trabajadores.put("Jorge", 2500000.0);

        System.out.println("\nLista actualizada");

        double acum = 0;
        for (double salario : trabajadores.values()) {
            acum += salario;
        }
        double promedio = acum / trabajadores.size();
        System.out.println("Salario promedio de los trabajadores: " + promedio);


    }
}
