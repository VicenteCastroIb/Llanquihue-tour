# LlanquihueTourApp

## Descripción

Aplicación de consola desarrollada en Java para la agencia de turismo **Llanquihue Tour**. El proyecto lee información de tours desde un archivo de texto (`tiposTour.txt`), crea objetos `ServicioTour` a partir de esos datos, los almacena en un `ArrayList`, y permite recorrer y filtrar la colección según la duración de cada tour.

Esta primera versión corresponde al módulo base de un sistema de gestión mayor, enfocado en demostrar:

- Lectura de archivos externos (`.txt`) usando `BufferedReader`.
- Separación de datos mediante `.split(";")`.
- Creación e instanciación de objetos a partir de datos externos.
- Almacenamiento en colecciones dinámicas (`ArrayList`).
- Recorrido y filtrado de la colección según una condición (duración del tour).

## Estructura de carpetas

```
LlanquihueTourApp/
├── src/
│   └── main/
│       ├── java/
│       │   ├── data/
│       │   │   └── GestorDatos.java
│       │   ├── model/
│       │   │   └── ServicioTour.java
│       │   └── ui/
│       │       └── Main.java
│       └── resources/
│           └── tiposTour.txt
├── pom.xml
└── README.md
```

- **model/**: contiene la clase `ServicioTour`, que representa los datos de un tour (nombre, tipo, zona, duración y precio), con sus getters, setters y `toString()`.
- **data/**: contiene la clase `GestorDatos`, encargada de leer el archivo `tiposTour.txt`, crear los objetos `ServicioTour` y almacenarlos en un `ArrayList`. También incluye los métodos para mostrar y filtrar la colección.
- **ui/**: contiene la clase `Main`, punto de entrada de la aplicación.
- **resources/**: contiene el archivo `tiposTour.txt` con los datos de los tours.

## Formato del archivo `tiposTour.txt`

Cada línea representa un tour, con los datos separados por punto y coma (`;`) en el siguiente orden:

```
nombreTour;tipoTour;zonaTour;duracionTour;precioTour
```

Ejemplo:
```
Tour Centro Histórico;Cultural;Centro;2;25000
Tour Aventura Cajón del Maipo;Aventura;Cajón del Maipo;8;55000
```

## Instrucciones para ejecutar

1. Cloná el repositorio:
   ```
   git clone https://github.com/VicenteCastroIb/llanquihue-tour.git
   ```
2. Abrí el proyecto en **IntelliJ IDEA**.
3. Verificá que el archivo `tiposTour.txt` se encuentre en `src/main/resources/`.
4. Ejecutá la clase `Main` ubicada en `src/main/java/ui/Main.java`.

Al ejecutar, el programa:
1. Lee el archivo `tiposTour.txt` y crea un objeto `ServicioTour` por cada línea.
2. Muestra todos los tours cargados en consola.
3. Filtra y clasifica cada tour según su duración:
   - **Corto**: 1 a 2 horas.
   - **Duración media**: 3 a 6 horas.
   - **Largo**: más de 6 horas.

## Autor
Vicente Castro
Proyecto desarrollado como actividad formativa de la asignatura Fundamentos de la Programación, DUOC UC.
