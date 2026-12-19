# Catálogo de aplicaciones en Java

Ejercicio de programación orientada a objetos. La consola crea fichas para aplicaciones móviles, web e IoT y calcula una puntuación a partir de la complejidad y los casos de prueba. Todo se ejecuta en memoria. La pregunta sobre la base de datos describe la aplicación analizada.

## Simulador en el navegador

Abre [demo/index.html](demo/index.html) desde la copia local. Selecciona un ejemplo, cambia los valores y pulsa **Restaurar** para recuperar los datos de ese tipo de aplicación. El simulador funciona sin instalar Java y aplica las mismas reglas de puntuación que la consola. Es un ejercicio didáctico y no mide la seguridad de una aplicación real.

## Ejecutar con JDK 21

Desde la raíz del repositorio, compila el módulo y las pruebas. Solo se necesita el JDK.

```sh
javac --release 21 -encoding UTF-8 -Xlint:all -Werror -d build Entrega_2M/src/module-info.java Entrega_2M/src/clases/*.java Entrega_2M/src/interfaces/*.java Entrega_2M/src/main/*.java Entrega_2M/test/main/*.java
java -p build -m Entrega_2M/main.Aplicacion
```

Elige **1** para móvil, **2** para web, **3** para IoT o **4** para salir. El programa admite espacios en los nombres, decimales con punto o coma y respuestas como `sí`, `si`, `s`, `no` o `n`. Si una respuesta no es válida, pide solo ese dato de nuevo.

Por ejemplo, escribe cada valor en una línea para obtener una ficha web de **70 puntos** y salir.

```text
2
Java
no
812
20,5
7
Vue 3
Spring Boot
4
```

Las fichas comparten lenguaje, uso de base de datos, líneas de código, complejidad y casos de prueba. Las líneas y los casos de prueba deben ser enteros no negativos. Cada tipo aporta sus propios datos.

- **Móvil** distingue tecnología nativa o híbrida y admite de 0 a 100 permisos.
- **Web** muestra el frontend y el backend por separado.
- **IoT** trata la interfaz gráfica y el Wi-Fi de forma independiente. El selector conserva las opciones del ejercicio original en `EProtocols`.

El segundo programa recoge permisos y los muestra en el orden natural de las cadenas de Java, distinguiendo mayúsculas de minúsculas.

```sh
java -p build -m Entrega_2M/main.MainArrayList
```

También puedes abrir [el simulador](demo/index.html) en un navegador y modificar los ejemplos sin instalar Java.

## Puntuación

La complejidad es un dato que introduce quien usa el programa. Las líneas de código se muestran por separado. La escala es una regla didáctica del ejercicio.

| Complejidad | Puntos iniciales |
| --- | ---: |
| De 0 a 10 | 100 |
| Mayor que 10 y hasta 20 | 90 |
| Mayor que 20 y hasta 50 | 70 |
| Mayor que 50 | 50 |

Se descuentan **20 puntos adicionales** si la complejidad es al menos 50 y hay 3000 casos de prueba o menos. La regla original quedaba oculta tras otra condición. Se aplica ahora de forma independiente. Así, con complejidad 50, se obtienen 50 puntos con 3000 pruebas y 70 con 3001.

## Código y pruebas

`AppSoftware` contiene la puntuación y la parte común de la ficha. `AppMobile`, `AppWeb` y `AppIoT` aportan sus características mediante polimorfismo. Los servicios del paquete `interfaces` crean las instancias. `Consola` centraliza la lectura y validación de datos.

Después de compilar, ejecuta las pruebas con el mismo JDK.

```sh
java -p build -m Entrega_2M/main.Pruebas
```

Los siete grupos comprueban los límites de la puntuación, las tres fichas, la recuperación ante entradas inválidas, la salida y el orden de los permisos. Si falla una comprobación, el proceso termina con un código distinto de cero.
