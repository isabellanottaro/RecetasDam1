# RecetasDam1
Este repositorio contiene ejercicios guiados para repasar paso a paso lo que hemos trabajado en la tercera evaluación 2026. 

Vamos a crear un sistema de recetas de cocina. Vamos a permitir que el usuario añada recetas, etc. 

## Paquetes (organización del código)

Incluiremos los siguientes paquetes: 

- app -> contiene el flujo del programa. Es donde guardaremos el main, muestra el menú, etc. 
- modelo -> Contiene las clases que representan objetos del mundo real. Por ejemplo, Receta, Ingrediente... 
- interfaces -> Contiene interfaces para que implementen los elementos del modelo.
- excepciones -> Contiene las excepciones que pueden surgir al ejecutar la aplicación.
- utilidades -> Contiene utilidades extra que no se enmarcan en otros elementos; por ejemplo, escribir a fichero o leer de fichero. 
- Elementos que se pueden usar en varias de las partes del código.

## Clase Receta

Crea una clase **abstracta** `Receta`. 

- La clase tendrá los atributos private `nombre` y `tiempoMinutos` y sus getters. Todas las recetas que hereden de esta clase tendrán esos valores.
- Crea el método abstracto `public void preparar()`.
- Implementa el método `toString()` de la receta que devuelva el nombre y tiempo de preparación. La firma del método es "public String toString()".
- Implementa los métodos `equals` y `hashCode` (puedes generarlos automáticamente desde IntelliJ;
- para implementarlos, **usa sólo la variable de nombre**. De esta forma, estaremos considerando el contenido del nombre como si fuese el ID de la receta.

## Herencia

En nuestro recetario manejamos postres, platos principales y entrantes. 
Crearemos 3 tipos de recetas: `RecetaPostre`, `RecetaEntrante` y `RecetaPrincipal`. 
Estas tienen que extender a la clase `Receta` para heredar sus métodos; el método `preparar()` que heredan (y, como era abstracto, tienen obligación de implementar), 
simplemente imprime por pantalla el tipo de receta y su nombre; 
por ejemplo, una `RecetaPostre` de nombre *Tarta de queso* imprimirá "Preparando la receta de postre: Tarta de queso". 

## Interfaces 

Creamos ahora un Interfaz que se llame `PlatoACompartir`. Este Interfaz sólo declara un método `public int getComensales();`. Después, hacemos que `RecetaEntrante` implemente dicho interfaz: en nuestro recetario, los entrantes son para compartir. Después de que hagamos esta operación, tendremos que definir dicha función `getComensales()` sólo para el `RecentaEntrante`. 

¿Cómo lo solucionamos? Con este "implements" estamos diciendo que una receta de entrantes está destinada a varios comensales; así que: 

1. A la RecetaEntrantes le añadimos un atributo `comensales`
2. El método `getComensales` que tenemos que implementar, simplemente devuelve ese valor.
3. ¿Y cómo hacemos que cada receta de entrantes nueva que creemos tenga configurado su número de comensales? Pues en el constructor; tenemos que incluir este nuevo valor en el constructor; esto es, cuando creemos la receta de nombre "Croquetas" tenemos que decir no sólo el nombre y el tiempo de preparación, sino también para cuantos comensales es. Antes era:
```
public RecetaEntrantes(String nombre, int duracionEnMinutos) {
  super(nombre, duracionEnMinutos); // dejamos que el constructor de la clase Receta inicialice lo necesario
}
```
Y ahora: 
```
public RecetaEntrantes(String nombre, int duracionEnMinutos, int comensales) {
  super(nombre, duracionEnMinutos); // dejamos que el constructor de la clase Receta inicialice lo necesario que viene heredado
  this.comensales = comensales; // Y las cosas propias de RecetaEntrantes las inicializamos en el constructor de RecetaEntrantes
}
```

Finalmente, modifica el método `toString()` de este tipo de receta para que también indique el número de comensales (en vez de usar el toString() genérico a todas las recetas, el que implementamos en *Receta*). 

## Uso de static/final 

Crea una clase `Configuracion` dentro del paquete de utilidades. Aquí queremos configurar la aplicación, para controlar qué recetas permitimos según unos parámetros. Así que queremos que el tiempo de preparación sea siempre entre 1 y 120 minutos, y el número de comensales de un plato sea siempre entre 1 y 4. Para ellos, creamos 4 constantes (public final static...) con esos valores: `COMENSALES_MAX`, `COMENSALES_MIN`, `TIEMPO_PREPARACION_MAX`, `TIEMPO_PREPARACION_MIN`  a las que asignamos los valores adecuados. 

## Excepciones 

Crearemos 2 excepciones: `TiempoIncorrectoException` y `ComensalesIncorrectosException`. Opcionalmente, puedes hacer que estas excepciones guarden internamente en variables el valor que genera que se lance la excepción y cuales eran sus límites. 

¿Dónde vamos a usar las excepciones? En los constructores de las recetas. Por ejemplo, si intentamos crear una receta con tiempo de preparación superior a `Configuracion.TIEMPO_PREPARACION_MAX` lanzamos `TiempoIncorrectoException`. 

Si por lo que sea has decidido implementar setters de los atributos relacionados con las excepciones, en los setters también tienes que comprobar que el valor es correcto antes de setearlo y lanzar una excepción si no lo es. 

## Guardar a fichero

Vamos a guardar las recetas a fichero, pero no vamos a leer. Simplemente, vamos a guardar el resultado del `toString()`de cada receta - una receta por línea. 

En el paquete de utilidades crea una clase `GestorFicheros`. Implementa el método `public static void guardarADisco(String path, String contenido)`; tiene que guardar en el path que le pasas (el path completo a un archivo) el contenido. 

Opcionalmente: si el fichero ya existe, no lo sobreescribas, sino que guarda las recetas al final del mismo (recuerda que `FileWriter`tiene un [constructor](https://docs.oracle.com/javase/8/docs/api/java/io/FileWriter.html#FileWriter-java.io.File-boolean-) que inicializa el puntero de escritura al final de un archivo en lugar de al principio) 

## Listas, Sets y Mapas 

En la clase `RecetarioElectronico`, en el paquete `app`, vamos a gestionar el recetario. Dicha clase tiene que mantener el conjunto de recetas creadas (un Set<Receta> recetas;) y un mapa que nos diga para cada tipo de receta cuantas hay. Por ejemplo, entrantes:10, principales: 4, postres:5. Ambos serán variales `static`: no vamos a crear un objeto que las contengan, sino que pertenecerán a la clase; lo hacemos así porque las vamos a usar en el `main`, que es static también (o sea, no es parte de un objeto, sino de una clase). 


## Programa principal

Crearemos un main sencillo en la clase `RecetarioElectronico`. Primero, inicializa las variables estáticas del apartado anterior. 

A continuación haz lo siguiente para inicializar nuestro recetario (puedes usar funciones auxiliares que crees para que quede más limpio): 
- Crea al menos 2 recetas de entrantes. Recuerda, cuando crea una receta la añades al Set de recetas, e incrementas el valor de número de recetas del tipo que sea que hemos guardado en el Map en 1.
- Crea de la misma manera al menos 2 recetas de principales.
- Crea de la misma manera 2 postres.
- Trata de volver a añadir uno de los postres creados. No debería de haberse añadido (y, no tienes que incrementar el número de recetas de postre). Recuerda, la operación [add](https://docs.oracle.com/javase/8/docs/api/java/util/Set.html#add-E-) devuelve `true`si lo pudo añadir, `false` si ya existía en el Set ese valor. 
- Trata de crear una receta con valores inválidos; tendrás que ponerla en un `try..catch`, y en el catch simplemente imprime por qué no es válida la receta en función de la excepción que se capture.

Después, muestra el resultado: 

- Muestra todas las recetas, una por línea (con el toString() de la receta).  
- Muestra el total de recetas creadas para cada tipo de receta. 
- Guarda las recetas en el fichero recetas.txt con la utilidad de guardar en disco.

## Rizar el rizo. Sólo para quien se aburra y quiera darle más. 

- Crea también la clase Ingrediente que tenga, aparte de lo que consideres, un `tipo` de ingrediente (proteína, hidrato, verdura, condimento) y una cantidad en gramos. Haz que dicho tipo sea un `Enum`.
- Haz que las recetas tengan un listado de ingredientes.
- Impide que las recetas principales no sean completas; tienen que tener al menos una proteína, un hidrato y una verdura - si no, lanzamos una excepción.
- Haz que las recetas tengan un método `getMacros()` que te imprima qué porcentaje de la receta es de cada tipo de ingrediente que contenga.

  




