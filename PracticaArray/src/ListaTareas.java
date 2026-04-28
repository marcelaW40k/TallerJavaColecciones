import java.util.ArrayList;
import java.util.List;

public class ListaTareas {
    public static void main(String[] args) {
        List<String> tareas = new ArrayList<>();
        //agregando tareas
        tareas.add("Levantarme");
        tareas.add("Ejercitarme");
        tareas.add("Desayunar");
        tareas.add("Estudiar JAVA");

        //Recorrer la lista
        System.out.println("******Lista de tareas******");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println("Tarea " + (i + 1) + ": " + tareas.get(i));
        }
        System.out.println("\nTarea completada: "+ tareas.get(1));

        //eliminar tareas completada
        tareas.remove(1);

        System.out.println("\nNumero de tareas pendientes: "+ tareas.size());
        System.out.println("*****Tareas pendientes*****");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println("Tarea " + (i + 1) + ": " + tareas.get(i));

        }


     }
}
