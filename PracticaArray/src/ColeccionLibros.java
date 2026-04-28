import java.util.HashSet;
import java.util.Set;

public class ColeccionLibros {
    public static void main(String[] args) {
        Set<String> libros = new HashSet<>();

        //agregando libros
        libros.add("Teoria de la relatividad");
        libros.add("Progamación POO");
        libros.add("El principito");
        libros.add("El principito");
        libros.add("El principito");
        libros.add("El caballero de la armadura oxidada");

        System.out.println("****Lista de libros****");
        String libroBuscado = "El principito";
        for (String libro: libros){
            boolean disponible = libro.contains(libroBuscado);
            System.out.println("- " + libro + " → Disponible: " + disponible);
        }

        //Total de libros unicos
        System.out.println("\nTotal de libros únicos: " + libros.size());

    }
}
