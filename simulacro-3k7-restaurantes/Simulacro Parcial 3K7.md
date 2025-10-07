# 🍽️ Simulacro Parcial – Sistema de Restaurantes  

## 📌 Propósito  

Este simulacro tiene como objetivo que los estudiantes preparen la **estructura base del proyecto** que luego se desarrollará en el examen parcial.  
El trabajo consiste en leer datos desde un archivo CSV, almacenarlos en una base de datos utilizando JPA y preparar un menú inicial con algunas consultas simples.  

---

## 📊 1. Enunciado  

Un **grupo de restaurantes** nos solicita un programa que se maneje mediante **menú de opciones**.  
El sistema debe:  

1. Leer la información de un archivo CSV llamado **`consumos.csv`**, que contendrá los datos de clientes, sucursales y platos consumidos.  
2. Cargar la información en una base de datos relacional.  
3. Permitir obtener algunos informes básicos sobre los datos cargados.  

### 📂 Estructura del archivo CSV  

Cada fila del archivo representa un **cliente** que realizó consumos en una sucursal. Los campos que contiene son:  

- **DniCliente (String):** documento del cliente.  
- **NombreCliente (String):** nombre completo.  
- **EmailCliente (String):** correo electrónico de contacto.  
- **TelefonoCliente (String):** número de teléfono.  
- **DireccionCliente (String):** domicilio registrado.  

- **NombrePlato (String):** nombre del plato consumido.  
- **CategoriaPlato (String):** categoría del plato (ejemplo: Entrada, Principal, Postre, Bebida).  
- **PrecioPlato (Decimal):** precio unitario del plato.  
- **CantidadConsumida (Int):** cantidad de unidades pedidas.  

- **Sucursal (String):** nombre de la sucursal del restaurante donde se realizó el consumo.  

---

## 🗂️ 2. Modelo de Datos  

A partir del CSV se desprenden **tres entidades principales**:  

- **Sucursal:** representa el local físico del restaurante.  
- **Cliente:** contiene los datos personales de cada cliente y a qué sucursal pertenece.  
- **PlatoConsumido:** representa un consumo realizado por el cliente (qué plato, de qué categoría, cuántas unidades y a qué precio).  

Las relaciones entre las entidades son:  

- Una **Sucursal** puede tener **muchos clientes**.  
- Un **Cliente** puede consumir **muchos platos**.  

---

## ⚖️ 3. Reglas de Negocio  

1. El **gasto total de un cliente** en un plato se calcula como:  

```
total = precio * cantidad
```


2. Si el cliente consume más de **3 unidades del mismo plato**, se aplica un **10% de descuento** sobre ese plato.  

3. El sistema debe poder calcular el **ingreso total por sucursal** en base a los consumos registrados.  

---

## 🛢️ 4. Base de Datos  

Se utilizará **H2** como motor de base de datos.  
El estudiante podrá configurarla de dos maneras:  

- **En memoria:** los datos se borran al cerrar el programa.  
- **En disco:** los datos se guardan en un archivo local.  

El script SQL de inicialización de tablas será provisto junto con el enunciado, o bien podrán generarse automáticamente mediante JPA.  

---

## 💾 5. Persistencia  

El programa debe:  

1. Leer el archivo **`consumos.csv`**.  
2. Crear las entidades y relaciones en la base de datos.  
3. Insertar los datos correspondientes.  

---

## 📋 6. Consultas (mínimas para el pre-enunciado)  

El programa deberá ofrecer en el menú **al menos dos opciones**:  

1. Listar todos los clientes con la sucursal a la que pertenecen y los platos consumidos.  
2. Mostrar el gasto total de cada cliente (aplicando las reglas de negocio).  

El resto de las consultas más complejas se detallarán en el enunciado final que se dará en clase.  

---

## ✅ Resultado esperado  

Con este simulacro, el estudiante debe haber:  

- Creado las **entidades del modelo** con JPA.  
- Configurado la conexión a **H2 (memoria o disco)**.  
- Implementado la **lectura del CSV** y carga en la base de datos.  
- Desarrollado un menú inicial con algunas opciones de consulta.  

---
