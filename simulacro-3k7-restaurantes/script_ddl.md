```
DROP TABLE IF EXISTS plato_consumido;
DROP TABLE IF EXISTS cliente;
DROP TABLE IF EXISTS sucursal;

CREATE TABLE sucursal (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dni VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    telefono VARCHAR(30),
    direccion VARCHAR(200),
    sucursal_id INT NOT NULL,
    CONSTRAINT fk_cliente_sucursal
        FOREIGN KEY (sucursal_id)
        REFERENCES sucursal(id)
);

CREATE TABLE plato_consumido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    cantidad INT NOT NULL CHECK (cantidad > 0),
    cliente_id INT NOT NULL,
    CONSTRAINT fk_plato_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES cliente(id)
);
```
