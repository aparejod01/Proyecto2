DROP DATABASE IF EXISTS allmyproducts;
CREATE DATABASE allmyproducts;

DROP TABLE if EXISTS Usuarios;
CREATE TABLE Usuarios ( id_usuario INT PRIMARY KEY, nombre_completo VARCHAR(100) NOT NULL, email VARCHAR(100) UNIQUE NOT NULL, contrasena VARCHAR(100) NOT NULL, reputacion DOUBLE );

DROP TABLE if EXISTS Productos;
CREATE TABLE Productos ( id_producto INT PRIMARY KEY, nombre_producto VARCHAR(50) NOT NULL, descripcion VARCHAR(200), precio DOUBLE NOT NULL, id_usuario INT NOT NULL, categoria ENUM('ALIMENTACION', 'ROPA', 'HIGIENE', 'ELECTRONICA'), FOREIGN KEY (id_usuario) REFERENCES Usuarios(id_usuario) );
INSERT INTO Usuarios (id_usuario, nombre_completo, email, contrasena, reputacion) VALUES (1, 'Juan Pérez', 'juan@example.com', '123abc', 4.5), (2, 'María López', 'maria@example.com', '124abc', 3.8), (3, 'Carlos Sánchez', 'carlos@example.com', '125abc', 5.0);
INSERT INTO Productos (id_producto, nombre_producto, descripcion, precio, id_usuario, categoria) VALUES (101, 'Camiseta', 'Camiseta de algodón talla M', 19.99, 1, 'ROPA'), (102, 'Smartphone', 'Teléfono Android gama media', 299.99, 2, 'ELECTRONICA'), (103, 'Pan integral', 'Pan artesanal con semillas', 2.50, 3, 'ALIMENTACION'), (104, 'Gel de baño', 'Gel de baño con aloe vera', 4.75, 1, 'HIGIENE');