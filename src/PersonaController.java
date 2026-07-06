import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class PersonaController {
    // Metodo A 
    public Set<Persona> filtrarYOrdenar(List<Persona> personas, int umbral){
        Set<Persona> personasUmbral = new TreeSet<>((p1,p2) -> {
            int compE = Integer.compare(p2.getEdad(), p1.getEdad());
            if(compE != 0){
                return compE;
            }
            int compN = p1.getNombre().compareToIgnoreCase(p2.getNombre());
            if(compN != 0){
                return compN;
            }
            return 0;
        }
    );
    for (Persona p : personas) {
        if(p.getEdad() >= umbral){
            personasUmbral.add(p);
        }  
    }
    return personasUmbral;
    }
    /// metodo B
    public Map<String, Set<String>> agruparPorRangoEdad(List<Persona> personas){
        Map<String, Set<String>> mapa = new TreeMap<>();

        Set<String> joven = new LinkedHashSet<>();
        Set<String> adulto = new LinkedHashSet<>();
        Set<String> mayor = new LinkedHashSet<>();

        mapa.put("JOVEN", joven);
        mapa.put("ADULTO", adulto);
        mapa.put("MAYOR", mayor);

        for (Persona persona : personas) {
            String nombre = persona.getNombre().split(" ")[0];
            if(persona.getEdad() < 30){
                joven.add(nombre);
            }else if(persona.getEdad() < 60)
                adulto.add(nombre);
            else{
                mayor.add(nombre);
            }  
        }
        return mapa;
    }
}
