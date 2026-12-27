CREATE DATABASE restaurante;
USE restaurante;

-- Las tablas se crean en orden alfabetico: se apagan las llaves foraneas mientras tanto
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `alertas`;
CREATE TABLE `alertas` (
  `id_alerta` int NOT NULL AUTO_INCREMENT,
  `mensaje` varchar(255) DEFAULT NULL,
  `fecha` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_alerta`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

DROP TABLE IF EXISTS `clientes`;
CREATE TABLE `clientes` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) DEFAULT NULL,
  `fecha_nacimiento` date DEFAULT NULL,
  `telefono` varchar(15) DEFAULT NULL,
  `direccion` varchar(200) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `clientes` VALUES (1,'Juan Pérez','1990-08-17','555-1234',NULL,NULL),(2,'María López','1985-08-17','555-5678',NULL,NULL),(3,'Carlos García','1978-12-05','555-9012',NULL,NULL),(4,'Ana Martínez','1992-04-21','555-3456',NULL,NULL),(5,'Luis Fernández','1980-11-11','555-7890',NULL,NULL),(6,'Lucía Gómez','1995-07-30','555-2345',NULL,NULL),(7,'Juan Pérez',NULL,'555-1234','Calle 123, Ciudad','juan.perez@example.com'),(8,'Ana Gómez',NULL,'555-5678','Avenida 456, Ciudad','ana.gomez@example.com'),(9,'Carlos López',NULL,'555-9012','Boulevard 789, Ciudad','carlos.lopez@example.com'),(10,'Juan Pérez',NULL,'555-1234','Calle 123, Ciudad','juan.perez@example.com'),(11,'Ana Gómez',NULL,'555-5678','Avenida 456, Ciudad','ana.gomez@example.com'),(12,'Carlos López',NULL,'555-9012','Boulevard 789, Ciudad','carlos.lopez@example.com'),(13,'Juan Pérez',NULL,'555-1234','Calle 123, Ciudad','juan.perez@example.com'),(14,'Ana Gómez',NULL,'555-5678','Avenida 456, Ciudad','ana.gomez@example.com'),(15,'Carlos López',NULL,'555-9012','Boulevard 789, Ciudad','carlos.lopez@example.com'),(16,'Juan Pérez',NULL,'555-1234','Calle 123, Ciudad','juan.perez@example.com'),(17,'Ana Gómez',NULL,'555-5678','Avenida 456, Ciudad','ana.gomez@example.com'),(18,'Carlos López',NULL,'555-9012','Boulevard 789, Ciudad','carlos.lopez@example.com');

DROP TABLE IF EXISTS `detalle_orden`;
CREATE TABLE `detalle_orden` (
  `id_detalle` int NOT NULL AUTO_INCREMENT,
  `id_orden` int DEFAULT NULL,
  `id_plato` int DEFAULT NULL,
  `cantidad` int DEFAULT NULL,
  `precio_unitario` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`id_detalle`),
  KEY `id_orden` (`id_orden`),
  KEY `id_plato` (`id_plato`),
  CONSTRAINT `detalle_orden_ibfk_1` FOREIGN KEY (`id_orden`) REFERENCES `ordenes` (`id_orden`),
  CONSTRAINT `detalle_orden_ibfk_2` FOREIGN KEY (`id_plato`) REFERENCES `menu` (`id_plato`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `detalle_orden` VALUES (1,1,1,2,7.50),(2,1,5,2,6.00),(3,2,4,1,10.50),(4,3,3,2,12.00),(5,4,2,3,5.25),(6,5,1,4,7.50);
DELIMITER ;;
CREATE TRIGGER `actualizar_total_orden` AFTER INSERT ON `detalle_orden` FOR EACH ROW BEGIN
    DECLARE v_total DECIMAL(10,2);

    -- Calcular el nuevo total de la orden
    SELECT SUM(cantidad * precio_unitario) INTO v_total
    FROM detalle_orden
    WHERE id_orden = NEW.id_orden;

    -- Actualizar el total de la orden
    UPDATE ordenes
    SET total = v_total
    WHERE id_orden = NEW.id_orden;
END;;
DELIMITER ;

DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu` (
  `id_plato` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) DEFAULT NULL,
  `descripcion` text,
  `precio` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`id_plato`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `menu` VALUES (1,'Ensalada César','Lechuga romana, crutones, parmesano y aderezo César',7.50),(2,'Sopa de tomate','Sopa cremosa de tomate con albahaca fresca',5.25),(3,'Pizza Margarita','Pizza con salsa de tomate, mozzarella y albahaca',12.00),(4,'Hamburguesa Clásica','Hamburguesa de carne con lechuga, tomate y queso cheddar',10.50),(5,'Tarta de manzana','Postre de manzana con canela y azúcar',6.00);

DROP TABLE IF EXISTS `mesas`;
CREATE TABLE `mesas` (
  `id_mesa` int NOT NULL AUTO_INCREMENT,
  `numero_mesa` int DEFAULT NULL,
  `capacidad` int DEFAULT NULL,
  `numero` int DEFAULT NULL,
  PRIMARY KEY (`id_mesa`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `mesas` VALUES (1,1,4,NULL),(2,2,2,NULL),(3,3,6,NULL),(4,4,4,NULL),(5,5,8,NULL),(6,NULL,4,1),(7,NULL,2,2),(8,NULL,6,3),(9,NULL,4,1),(10,NULL,2,2),(11,NULL,6,3),(12,NULL,4,1),(13,NULL,2,2),(14,NULL,6,3);

DROP TABLE IF EXISTS `ordenes`;
CREATE TABLE `ordenes` (
  `id_orden` int NOT NULL AUTO_INCREMENT,
  `id_mesa` int DEFAULT NULL,
  `fecha` date DEFAULT NULL,
  `hora` time DEFAULT NULL,
  `total` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`id_orden`),
  KEY `id_mesa` (`id_mesa`),
  CONSTRAINT `ordenes_ibfk_1` FOREIGN KEY (`id_mesa`) REFERENCES `mesas` (`id_mesa`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `ordenes` VALUES (1,1,'2024-08-18','19:30:00',28.50),(2,2,'2024-08-18','20:00:00',10.50),(3,3,'2024-08-18','20:45:00',24.00),(4,4,'2024-08-18','21:00:00',17.50),(5,5,'2024-08-18','21:30:00',38.00);

DROP TABLE IF EXISTS `platos`;
CREATE TABLE `platos` (
  `id_plato` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `precio` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_plato`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `platos` VALUES (1,'Pizza Margarita','Pizza con tomate, mozzarella y albahaca',120.00),(2,'Ensalada César','Lechuga, crutones, parmesano y aderezo César',80.00),(3,'Pasta Carbonara','Pasta con salsa de huevo, panceta y queso',150.00);

DROP TABLE IF EXISTS `reservas`;
CREATE TABLE `reservas` (
  `id_reserva` int NOT NULL AUTO_INCREMENT,
  `id_mesa` int DEFAULT NULL,
  `nombre_cliente` varchar(100) DEFAULT NULL,
  `fecha` date DEFAULT NULL,
  `hora` time DEFAULT NULL,
  PRIMARY KEY (`id_reserva`),
  KEY `id_mesa` (`id_mesa`),
  CONSTRAINT `reservas_ibfk_1` FOREIGN KEY (`id_mesa`) REFERENCES `mesas` (`id_mesa`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

DELIMITER ;;
CREATE EVENT `limpiar_reservas_antiguas` ON SCHEDULE EVERY 1 DAY STARTS '2024-08-17 00:00:00' ON COMPLETION NOT PRESERVE ENABLE DO BEGIN
    DELETE FROM reservas
    WHERE fecha < CURDATE();
END;;
DELIMITER ;

DELIMITER ;;
CREATE PROCEDURE `registrar_reserva`(
    IN p_nombre_cliente VARCHAR(100),
    IN p_numero_mesa INT,
    IN p_fecha DATE,
    IN p_hora TIME,
    IN p_crear_orden BOOLEAN
)
BEGIN
    DECLARE v_id_reserva INT;
    DECLARE v_id_mesa INT;

    -- Verificar si la mesa existe
    SELECT id_mesa INTO v_id_mesa
    FROM mesas
    WHERE numero_mesa = p_numero_mesa;

    IF v_id_mesa IS NULL THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'La mesa especificada no existe';
    END IF;

    -- Insertar la reserva
    INSERT INTO reservas (id_mesa, nombre_cliente, fecha, hora)
    VALUES (v_id_mesa, p_nombre_cliente, p_fecha, p_hora);

    -- Obtener el ID de la reserva recién insertada
    SET v_id_reserva = LAST_INSERT_ID();

    -- Si se indica que se debe crear una orden inicial
    IF p_crear_orden THEN
        INSERT INTO ordenes (id_mesa, fecha, hora, total)
        VALUES (v_id_mesa, p_fecha, p_hora, 0.00);
    END IF;
END ;;
DELIMITER ;


SET FOREIGN_KEY_CHECKS = 1;
