# Evaluación de Estructuras de Datos - Set y Map

# Método A: filtrarYOrdenar

## 1. ¿Qué implementación de Set se utilizó?

Se utilizó un **TreeSet<Persona>** junto con un **Comparator** personalizado para almacenar las personas filtradas.

```java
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
});
```

## 2. ¿Por qué se eligió esta implementación?

Se eligió **TreeSet** porque permite mantener los elementos ordenados automáticamente y, además, no permite elementos duplicados.

De esta manera no es necesario ordenar la colección manualmente ni verificar si un elemento ya existe antes de agregarlo.

## 3. ¿Cómo se garantiza la unicidad de los datos?

La unicidad se controla mediante el **Comparator**.

Primero se comparan las edades de las personas. Si las edades son diferentes, el orden queda definido por la edad.

Si ambas personas tienen la misma edad, se comparan los nombres utilizando `compareToIgnoreCase()`, ignorando mayúsculas y minúsculas.

Cuando el comparador devuelve **0**, el `TreeSet` considera que ambas personas son iguales y conserva únicamente una.

## 4. ¿Cómo se conserva el orden de los resultados?

El orden se define mediante el **Comparator**.

Los criterios utilizados son:

- Edad descendente.
- Nombre ascendente ignorando mayúsculas.

El `TreeSet` mantiene automáticamente ese orden cada vez que se agrega un elemento.

## 5. ¿Cómo funciona la lógica del método?

El método recibe una lista de personas y una edad mínima.

Primero crea un `TreeSet` con el criterio de orden requerido.

Luego recorre toda la lista.

Si la edad de una persona es mayor o igual al umbral indicado, la agrega al `TreeSet`.

Al finalizar el recorrido, devuelve un conjunto que contiene únicamente las personas que cumplen el filtro, ordenadas y sin duplicados.

---

# Método B: agruparPorRangoEdad

## 1. ¿Qué implementación de Map y Set se utilizó?

Se utilizó un **TreeMap<String, Set<String>>** para almacenar los grupos por rango de edad.

Como valores del mapa se utilizaron **LinkedHashSet<String>**.

```java
Map<String, Set<String>> mapa = new TreeMap<>();

Set<String> joven = new LinkedHashSet<>();
Set<String> adulto = new LinkedHashSet<>();
Set<String> mayor = new LinkedHashSet<>();
```

## 2. ¿Por qué se eligieron estas implementaciones?

Se eligió **TreeMap** porque mantiene las claves ordenadas alfabéticamente.

Las claves utilizadas son:

- ADULTO
- JOVEN
- MAYOR

Se eligió **LinkedHashSet** porque elimina nombres repetidos y conserva el orden en que fueron agregados.

## 3. ¿Cómo se garantiza la unicidad de los datos?

Para cada persona se obtiene únicamente el primer nombre utilizando:

```java
String nombre = persona.getNombre().split(" ")[0];
```

Ese nombre se almacena en un `LinkedHashSet`.

Como esta estructura no permite elementos repetidos, si existen varias personas con el mismo primer nombre, solo se almacena una vez.

Ejemplo:

Juan Pérez

Juan Morales

Juan Castillo

Resultado:

Juan

## 4. ¿Cómo se conserva el orden de los resultados?

El `LinkedHashSet` conserva el orden en que aparecen los nombres dentro de la lista original.

El `TreeMap` mantiene las categorías ordenadas alfabéticamente.

De esta forma se cumple tanto el orden de las claves como el orden de aparición de los nombres.

## 5. ¿Cómo funciona la lógica del método?

El método recibe una lista de personas.

Primero crea un `TreeMap` con tres categorías:

- JOVEN
- ADULTO
- MAYOR

Después recorre toda la lista.

Para cada persona obtiene el primer nombre mediante `split(" ")[0]`.

Luego clasifica a la persona según su edad:

- Menor de 30 años → JOVEN.
- Entre 30 y 59 años → ADULTO.
- Mayor o igual a 60 años → MAYOR.

Finalmente agrega el primer nombre al conjunto correspondiente y devuelve el mapa con todas las categorías.

---

# Conclusión

En esta solución se utilizaron las estructuras de datos que mejor se adaptan a los requisitos del problema.

El `TreeSet` permitió filtrar, ordenar y eliminar duplicados en una sola estructura.

El `TreeMap` permitió mantener las categorías ordenadas automáticamente, mientras que el `LinkedHashSet` eliminó nombres repetidos respetando el orden de aparición de los datos.