CREATE DATABASE empresa;
USE empresa;

DROP TABLE IF EXISTS `departamentos`;
CREATE TABLE `departamentos` (
  `id_departamento` int NOT NULL,
  `nombre` varchar(100) DEFAULT NULL,
  `ubicacion` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id_departamento`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `departamentos` VALUES (1,'Vemtas','CDMX'),(2,'NULL','Guadaljara'),(3,'Administracion',NULL),(4,'Vemtas','CDMX');

DROP TABLE IF EXISTS `empleados`;
CREATE TABLE `empleados` (
  `id_empleado` int NOT NULL,
  `nombre` varchar(100) DEFAULT NULL,
  `puesto` varchar(50) DEFAULT NULL,
  `fecha_contratacion` date DEFAULT NULL,
  `salario` decimal(10,2) DEFAULT NULL,
  `direccion` varchar(150) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id_empleado`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `empleados` VALUES (1,'Juaan Perez','Gerent','2010-05-10',80000.00,'Calle Reforma #123, Col. Centro','juanperez@softwaresys.example'),(2,'Maria Lopéz','Venedorr',NULL,45000.00,'Av. Insurgentes #456, Col. Roma','marialopez@softwaresys'),(3,'Luis Gracia','NULL','2015-03-15',50000.00,'Calle Juarez #78, Col. Del Valle',NULL),(4,'Pedro Hernandéz','Vendedorr','2013-11-20',70000.00,'Blvd. Hidalgo #100, Col. Morelos','pedro@softwaresis.example'),(5,'Juan Perez','Gerente','2010-05-10',60000.00,'Calle Reforma #123, Col. Centro','juanperez@softwaresys.example'),(6,'Ana Martines','Gerente','2025-01-01',95000.00,'Av. Universidad #999, Col. Polanco','ana@softwaresys..example'),(7,'Carlos Ramíres','Secretaría','2016-08-22',50000.00,'Calle Madero #50, Col. Centro','carlosramires@softwaresys.example');

DROP TABLE IF EXISTS `ventas`;
CREATE TABLE `ventas` (
  `id_venta` int NOT NULL,
  `id_empleado` int DEFAULT NULL,
  `monto` decimal(10,2) DEFAULT NULL,
  `fecha` date DEFAULT NULL,
  PRIMARY KEY (`id_venta`),
  KEY `id_empleado` (`id_empleado`),
  CONSTRAINT `ventas_ibfk_1` FOREIGN KEY (`id_empleado`) REFERENCES `empleados` (`id_empleado`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `ventas` VALUES (1,1,25000.00,'2022-05-10'),(2,2,-5000.00,'2021-10-20'),(3,3,15000.00,'2023-07-30'),(4,5,25000.00,'2022-05-10'),(5,6,30000.00,'2025-12-01'),(6,7,NULL,'2020-03-15');
