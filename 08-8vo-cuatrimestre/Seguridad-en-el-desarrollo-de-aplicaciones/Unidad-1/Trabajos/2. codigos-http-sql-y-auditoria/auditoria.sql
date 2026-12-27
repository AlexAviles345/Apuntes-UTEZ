-- Registro de auditoría genérico para una tabla de MySQL 8.
-- Un encabezado por cada cambio y un detalle por cada columna que cambió.

DROP DATABASE IF EXISTS ejemplo_auditoria;
CREATE DATABASE ejemplo_auditoria CHARACTER SET utf8mb4;
USE ejemplo_auditoria;

-- 1. Tabla auditable: guarda quién y cuándo la creó y la cambió por última vez.
CREATE TABLE producto (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(80)    NOT NULL,
    precio         DECIMAL(10, 2) NOT NULL CHECK (precio >= 0),
    creado_en      TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    creado_por     VARCHAR(60)    NOT NULL,
    modificado_en  TIMESTAMP      NULL ON UPDATE CURRENT_TIMESTAMP,
    modificado_por VARCHAR(60)    NULL,
    eliminado_en   TIMESTAMP      NULL
);

-- 2. Registro genérico: sirve para cualquier tabla.
CREATE TABLE auditoria (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha     TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    tabla     VARCHAR(64)  NOT NULL,
    fila      VARCHAR(64)  NOT NULL,
    operacion ENUM('INSERT', 'UPDATE', 'DELETE') NOT NULL,
    usuario   VARCHAR(60)  NOT NULL,
    INDEX (tabla, fila, fecha)
);

CREATE TABLE auditoria_detalle (
    auditoria_id   BIGINT      NOT NULL,
    columna        VARCHAR(64) NOT NULL,
    valor_anterior TEXT        NULL,
    valor_nuevo    TEXT        NULL,
    PRIMARY KEY (auditoria_id, columna),
    FOREIGN KEY (auditoria_id) REFERENCES auditoria (id)
);

-- 3. El disparador escribe el registro. La aplicación indica su usuario en @usuario_app.
DELIMITER //
CREATE TRIGGER producto_au AFTER UPDATE ON producto FOR EACH ROW
BEGIN
    DECLARE registro BIGINT;

    IF NOT (OLD.nombre <=> NEW.nombre AND OLD.precio <=> NEW.precio) THEN
        INSERT INTO auditoria (tabla, fila, operacion, usuario)
        VALUES ('producto', NEW.id, 'UPDATE', COALESCE(@usuario_app, USER()));
        SET registro = LAST_INSERT_ID();

        IF NOT (OLD.nombre <=> NEW.nombre) THEN
            INSERT INTO auditoria_detalle VALUES (registro, 'nombre', OLD.nombre, NEW.nombre);
        END IF;
        IF NOT (OLD.precio <=> NEW.precio) THEN
            INSERT INTO auditoria_detalle VALUES (registro, 'precio', OLD.precio, NEW.precio);
        END IF;
    END IF;
END //
DELIMITER ;

-- 4. Prueba.
INSERT INTO producto (nombre, precio, creado_por) VALUES ('Teclado', 450, 'ana');

SET @usuario_app = 'luis';
UPDATE producto SET precio = 399, modificado_por = 'luis' WHERE id = 1;
UPDATE producto SET precio = 399, modificado_por = 'luis' WHERE id = 1;   -- No cambia nada: no se registra

SELECT a.fecha, a.usuario, a.operacion, a.tabla, a.fila, d.columna, d.valor_anterior, d.valor_nuevo
FROM auditoria a
JOIN auditoria_detalle d ON d.auditoria_id = a.id;
