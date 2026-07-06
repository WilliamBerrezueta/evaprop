// para sacar el primer nombre usamos el split
    // cuando encuentre un espacio va a divir la palabra en un arreglo de Strings
    // va a retornar, "Juan","Perez" y para quedarnos con el primer nombre sacamos la posicion 0.
    // String[] palabras = nombre.split(" ");
    // String primerNombre = palabras[0];
    // String pNombre = nombre.split("")[0];



    public Set<Persona> filtrarYOrdenar(List<Persona> personas, int umbral) {

    // metodo A

    Set<Persona> personasUmbral = new TreeSet<>((p1, p2) -> {
            int compE = Integer.compare(p2.getEdad(), p1.getEdad());
            if (compE != 0) {
                return compE;
            }
            int compN = p1.getNombre().compareToIgnoreCase(p2.getNombre());

            if (compN != 0) {
                return compN;
            }
            return 0;
        }
    );
    for (Persona p : personas) {
        if (p.getEdad() >= umbral) {
            personasUmbral.add(p);
        }
    }
    return personasUmbral;
}

/// metodo B
    public Map<String,Set<String>> agruparPorRangoEdad(List<Persona> personas){
 
    Map<String,Set<String>> mapa = new TreeMap<>();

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

        // ==========================
        // MÉTODO A
        // ==========================
        System.out.println("===== MÉTODO A =====");
        System.out.println("Personas con edad mayor o igual a 20:");

        Set<Persona> resultado = controller.filtrarYOrdenar(personas, 20);

        for (Persona persona : resultado) {
            System.out.println(persona);
        }

        // ==========================
        // MÉTODO B
        // ==========================
        System.out.println("\n===== MÉTODO B =====");

        Map<String, Set<String>> mapa = controller.agruparPorRangoEdad(personas);

        for (Map.Entry<String, Set<String>> entry : mapa.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }