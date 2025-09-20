# Procesamiento de archivos CSV - Ventas E-commerce

En este trabajo práctico vamos a **simular el procesamiento de ventas de una tienda online** a partir de un archivo CSV.

## Estructura del archivo CSV

El archivo se llama `orders.csv` y tiene la siguiente estructura (separado por comas):

```
id_order,date,customer_id,customer_name,product_id,product_name,category,quantity,unit_price,total_price,payment_method,status
1,2023-01-15,C001,Juan Pérez,P101,Smartphone,Electrónica,1,850.00,850.00,Tarjeta,Completed
2,2023-01-15,C002,Ana Gómez,P203,Zapatillas,Deportes,2,60.00,120.00,Efectivo,Completed
3,2023-01-16,C001,Juan Pérez,P305,Cafetera,Hogar,1,95.00,95.00,Tarjeta,Returned
...
```

### Campos del CSV

- `id_order`: identificador único de la orden  
- `date`: fecha de la compra (YYYY-MM-DD)  
- `customer_id`: código único del cliente  
- `customer_name`: nombre y apellido del cliente  
- `product_id`: código del producto  
- `product_name`: nombre del producto  
- `category`: categoría del producto (Ej: Electrónica, Hogar, Deportes, etc.)  
- `quantity`: cantidad de unidades compradas  
- `unit_price`: precio unitario del producto  
- `total_price`: precio total de la compra (quantity * unit_price)  
- `payment_method`: medio de pago (Tarjeta, Efectivo, Transferencia, etc.)  
- `status`: estado de la orden (`Completed`, `Returned`, `Cancelled`, etc.)  

## Consignas

### 1. Lectura del archivo CSV
- Leer el archivo `orders.csv` y cargar los datos en una colección de objetos `Order`.

### 2. Cálculos por registro
- Calcular el **descuento aplicado** si el `total_price` < `(quantity * unit_price)` (siempre 0 si no hay diferencia).  
- Determinar un flag booleano `isReturned` si `status = "Returned"`.  

### 3. Reportes (usando Streams y Colecciones)
Implementar métodos que permitan obtener:  
- **Top 5 clientes con mayor gasto total** en la temporada seleccionada (año).  
- **Categoría más vendida** en cantidad de productos y en facturación total.  
- **Producto más vendido** (en cantidad) y **producto con mayor facturación**.  
- **Tasa de devoluciones** por categoría (%) y el **cliente con menor tasa de devoluciones** (mínimo 5 compras).  
- **Medio de pago más usado** y su porcentaje sobre el total.  
- **Cliente "VIP"**: mayor **ticket promedio** (total gastado / cantidad de compras).  

### 4. Menú de opciones
Implementar un menú simple en consola que permita al usuario:  
1. Elegir un año (`season`) para analizar (por defecto: el más reciente presente en el CSV).  
2. Explorar cada uno de los reportes anteriores.  

### 5. Bonus (opcional)
- Permitir **filtrar por categoría** y recalcular los reportes solo para esa categoría.  
- Agregar una opción que muestre la **evolución de gasto de un cliente** (por mes).  

## Entregables

- Clase `Order` que represente una compra individual.  
- Clase `CsvParser` para leer `orders.csv` (manejar encabezado y separador).  
- Clase `EcommerceStatsService` con métodos estáticos que resuelvan cada reporte mediante **Streams**.  
- Clase `MenuApp` con el flujo principal y el menú de usuario.  

## Requisitos Técnicos

### Tecnologías
- **Java 21**  
- **Maven 3.9+**  
- **JUnit 5** para testing  
- **Lombok** para reducir código boilerplate

### Estructura del Proyecto

```
src/
├── main/java/com/edu/frcutn/backend/ecommerce/
│   ├── MenuApp.java
│   ├── util/CsvParser.java
│   ├── service/
│   │   └── EcommerceStatsService.java
│   └── model/
│       └── Order.java
└── test/java/com/edu/frcutn/backend/ecommerce/
    └── [mismos paquetes que main]
resources/
└── files/
    └── orders.csv
```

### Cargar recursos desde `resources/files`

```java
URL fileUrl = MenuApp.class.getResource("/files/orders.csv");
Path path = Paths.get(fileUrl.toURI());
```

## Comandos Útiles

### Compilar el proyecto
```bash
mvn clean compile
```

### Ejecutar la aplicación
```bash
mvn exec:java -Dexec.mainClass="com.edu.frcutn.backend.ecommerce.MenuApp"
```

### Ejecutar tests
```bash
mvn test
```

### Limpiar y compilar
```bash
mvn clean compile
```

---

**FRC-UTN - Backend de Aplicaciones**
