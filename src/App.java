import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
        PersonaController controller = new PersonaController();

        List<Persona> personas = new ArrayList<>();

        personas.add(new Persona("Juan Pérez", 25));
        personas.add(new Persona("Ana Ruiz", 40));
        personas.add(new Persona("Carlos Soto", 40));
        personas.add(new Persona("Pedro Gómez", 70));
        personas.add(new Persona("María López", 18));
        personas.add(new Persona("juan pérez", 25)); // Duplicado lógico
        personas.add(new Persona("Juan Morales", 28));
        personas.add(new Persona("Ana Torres", 35));
        personas.add(new Persona("Pedro Castillo", 65));

        System.out.println();
        System.out.println("=========Metodo A =========");
        System.out.println("Umbral 20");

        Set<Persona> resultado = controller.filtrarYOrdenar(personas, 20);

        for (Persona persona : resultado) {
            
            System.out.println(persona);
        }

        System.out.println();
        System.out.println("=========Metodo B=========");

        Map<String, Set<String>> mapa = controller.agruparPorRangoEdad(personas);

        for (Map.Entry<String, Set<String>> rEntry : mapa.entrySet()) {

            System.out.println(rEntry.getKey() + " -> " + rEntry.getValue());
            
        }
    }
}
