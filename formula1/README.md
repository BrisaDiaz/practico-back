# Procesamiento de archivos CSV - Fórmula 1

En este trabajo práctico vamos a **simular el procesamiento de resultados de carreras de Fórmula 1** a partir de un archivo CSV.

El archivo se llama `results.csv` y tiene la siguiente estructura (separado por comas):

```
id_result,season,round,grand_prix,date,driver_id,driver_name,team,grid,position,laps,time_ms,points,status
1,2023,1,Bahrain,2023-03-05,PER,Sergio Pérez,Red Bull,2,2,57,5758234,18,Finished
2,2023,1,Bahrain,2023-03-05,VER,Max Verstappen,Red Bull,1,1,57,5730121,25,Finished
3,2023,1,Bahrain,2023-03-05,ALO,Fernando Alonso,Aston Martin,5,3,57,5798450,15,Finished
...
```

Cada fila representa el **resultado de un piloto** en una carrera, con los siguientes datos:

import java.util.List;

- `id_result`: identificador único del resultado
- `season`: temporada
- `round`: número de carrera dentro de la temporada
- `grand_prix`: nombre del Gran Premio
- `date`: fecha de la carrera (YYYY-MM-DD)
- `driver_id`: código de piloto
- `driver_name`: nombre y apellido del piloto
- `team`: escudería
- `grid`: posición de largada
- `position`: posición final (1 = ganador); usar `DNF` si no terminó la carrera (en el CSV se codifica con `status != "Finished"`)
- `laps`: vueltas completadas
- `time_ms`: tiempo total de carrera en milisegundos (para pilotos que terminaron)
- `points`: puntos obtenidos según reglamento
- `status`: estado del resultado (`Finished`, `DNF`, `DSQ`, etc.)

---

## Consignas

1. **Lectura del archivo CSV**
   - Leer el archivo `results.csv` y cargar los datos en una colección de objetos `RaceResult`.

2. **Cálculos por registro**
   - Calcular para cada resultado la **ganancia de posiciones**: `grid - position` (si el piloto **terminó** la carrera). Si no terminó, considerar la ganancia como `0`.
   - Determinar un flag booleano `isPodium` si `position` ∈ {1,2,3}.

3. **Reportes (usando Streams y Colecciones)**
   Implementar métodos que permitan obtener:
   - **Top 5 pilotos con más puntos** acumulados en la temporada seleccionada.
   - **Escudería con más puntos** acumulados en la temporada seleccionada.
   - **Piloto con más victorias** (position = 1) y **piloto con más podios**.
   - **Tasa de DNF** (no terminadas) por escudería (en %) y el **piloto con menor tasa de DNF** (mínimo 5 carreras disputadas).
   - **Gran Premio más “lento”** (mayor `time_ms` promedio entre los pilotos que terminaron) y **más “rápido”** (menor `time_ms` promedio).
   - **Piloto “remontador”**: mayor **promedio** de posiciones ganadas `(grid - position)` a lo largo de sus carreras terminadas.

4. **Menú de opciones**
   - Implementar un menú simple en consola que permita al usuario:
     1. Elegir una temporada (`season`) para analizar (por defecto: la más reciente presente en el CSV).
     2. Explorar cada uno de los reportes anteriores.
     3. **Exportar** cada reporte a un archivo CSV dentro de `./out/` con un nombre representativo (por ejemplo: `top5_pilotos_{season}.csv`).

5. **Exportar resultados**
   - Cada reporte que el usuario elija exportar debe generarse en la carpeta `out/` con encabezados claros.
   - Formato sugerido para algunos reportes:
     - `top5_pilotos_{season}.csv`: `driver_id,driver_name,total_points,wins,podiums`
     - `escuderias_puntos_{season}.csv`: `team,total_points,wins,podiums,dnf_rate`
     - `gran_premio_ritmo_{season}.csv`: `grand_prix,avg_time_ms,finished_count`
     - `remontadores_{season}.csv`: `driver_id,driver_name,avg_positions_gained,races_count`

6. **Bonus (opcional)**
   - Permitir **filtrar por escudería** y recalcular los reportes solo para esa escudería.
   - Agregar una opción que muestre la **evolución de puntos por piloto** (por ronda) y la exporte a CSV (`driver_points_curve_{driver_id}_{season}.csv`).

---

## Entregables

- Clase `RaceResult` que represente un resultado individual.
- Clase `CsvParser` para leer `results.csv` (manejar encabezado y separador).
- Clase `F1StatsService` con métodos estáticos que resuelvan cada reporte mediante **Streams**.
- Clase `MenuApp` con el flujo principal y el menú de usuario.
- Archivos CSV generados en `out/` según las opciones elegidas.

---

## Requisitos Técnicos

### Tecnologías
- **Java 21**
- **Maven 3.9+**
- **JUnit 5** para testing

### Estructura del Proyecto (sugerida)
```
src/
├── main/java/com/edu/frcutn/backend/f1/
│   ├── MenuApp.java 
│   ├── util/CsvParser.java
│   ├── service/ 
│   │    └── F1StatsService.java          
│   └── model/
│       └── RaceResult.java
└── test/java/com/edu/frcutn/backend/f1/
    └── [mismos paquetes que main]
resources/
└── files/
    └── results.csv
```

> Tip: para cargar recursos desde `resources/files` podés usar:
>
> ```java
> URL fileUrl = MenuApp.class.getResource("/files/results.csv");
> Path path = Paths.get(fileUrl.toURI());
> ```

## Comandos Útiles

### Compilar el proyecto
```bash
mvn clean compile
```

### Ejecutar tests
```bash
mvn test
```

### Ejecutar la aplicación
```bash
mvn exec:java -Dexec.mainClass="com.edu.frcutn.backend.f1.MenuApp"
```

## Notas Importantes

- El proyecto debe compilar sin errores.
- **Usar colecciones y streams** con estilo funcional donde aplique.
- Manejar excepciones y datos faltantes del CSV de forma robusta.
- El código debe seguir convenciones de Java.

---

**FRC-UTN - Backend de Aplicaciones**  
