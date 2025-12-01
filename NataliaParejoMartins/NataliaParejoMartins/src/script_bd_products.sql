drop DATABASE if EXISTS allMyProducts;
CREATE DATABASE allMyProducts;

CREATE TABLE USUARIOS ( dni_usuario VARCHAR(15) NOT NULL PRIMARY KEY, nombre VARCHAR(50) NOT NULL, email VARCHAR(100) UNIQUE NOT NULL, contrasena VARCHAR(200) NOT NULL, reputacion INT );

CREATE TABLE SUPERMERCADO ( id_supermercado INT NOT NULL AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL, ubicacion VARCHAR(200) NOT NULL );

CREATE TABLE CATEGORIAS ( id_categoria INT NOT NULL AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL, descripcion VARCHAR(200) );

CREATE TABLE PRODUCTOS ( id_producto INT NOT NULL AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL, descripcion VARCHAR(200), precio DECIMAL(10,2) NOT NULL, id_supermercado INT, id_categoria INT, FOREIGN KEY (id_supermercado) REFERENCES SUPERMERCADO(id_supermercado), FOREIGN KEY (id_categoria) REFERENCES CATEGORIAS(id_categoria) );

CREATE TABLE COMENTARIOS ( id_comentario INT NOT NULL AUTO_INCREMENT PRIMARY KEY, contenido VARCHAR(500) NOT NULL, fecha DATE NOT NULL, valoracion INT CHECK (valoracion >= 0), dni_usuario VARCHAR(15), id_producto INT, FOREIGN KEY (dni_usuario) REFERENCES USUARIOS(dni_usuario), FOREIGN KEY (id_producto) REFERENCES PRODUCTOS(id_producto) );


INSERT INTO USUARIOS (dni_usuario, nombre, email, contrasena, reputacion) VALUES ('12345678A', 'Ana López', 'ana.lopez@educarex.es', '1234', 10), ('23456789B', 'Carlos Pérez', 'carlos.perez@educarex.es', '1235', 20), ('34567890C', 'María García', 'maria.garcia@educarex.es', '1236', 15), ('45678901D', 'Juan Sánchez', 'juan.sanchez@educarex.es', '1237', 5);

INSERT INTO SUPERMERCADO (nombre, ubicacion) VALUES ('Mercadona', 'Calle Mayor 12, Madrid'), ('Carrefour', 'Av. Andalucía 45, Sevilla'), ('Lidl', 'Calle Gran Vía 100, Barcelona'), ('Dia', 'Plaza España 3, Valencia');

INSERT INTO CATEGORIAS (nombre, descripcion) VALUES ('Bebidas', 'Refrescos, zumos y agua'), ('Snacks', 'Patatas fritas, frutos secos y galletas'), ('Lácteos', 'Leche, yogures y quesos'), ('Carnes', 'Pollo, ternera y cerdo');

INSERT INTO PRODUCTOS (nombre, descripcion, precio, id_supermercado, id_categoria) VALUES ('Coca-Cola 1L', 'Refresco de cola', 1.20, 1, 1), ('Patatas fritas', 'Bolsa de 200g', 1.50, 2, 2), ('Leche entera', 'Brick de 1L', 0.90, 3, 3), ('Pechuga de pollo', 'Bandeja de 500g', 4.50, 4, 4);

INSERT INTO COMENTARIOS (contenido, fecha, valoracion, dni_usuario, id_producto) VALUES ('Muy buen sabor y refrescante', '2025-11-20', 5, '12345678A', 1), ('Crujientes y sabrosas', '2025-11-21', 4, '23456789B', 2), ('La leche está fresca y de buena calidad', '2025-11-22', 5, '34567890C', 3), ('El pollo estaba tierno y bien envasado', '2025-11-23', 4, '45678901D', 4);
