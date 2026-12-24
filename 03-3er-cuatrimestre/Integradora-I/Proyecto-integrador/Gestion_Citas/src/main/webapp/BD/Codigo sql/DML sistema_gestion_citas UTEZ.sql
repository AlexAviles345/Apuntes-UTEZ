USE gestion_citas;

-- Informacion para la tabla de carreras
-- SELECT * FROM carrera;

INSERT INTO carrera VALUES(null, 'TSU en Mantenimiento, área industrial', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Mecatrónica, área automatización', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Procesos industriales, área manufactura', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Nanotecnología, área materiales', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Diseño y moda industrial, área producción', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Tecnologías de la información, área desarrollo de software multiplataforma', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Diseño digital, área animación', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Tecnologías de la Información, área infraestructura de redes digitales', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Desarrollo de negocios, área mercadotecnia', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Administración, área capital humano', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Terapia física, área turismo de salud y bienestar', 'TSU');
INSERT INTO carrera VALUES(null, 'TSU en Terapia física, área rehabilitación', 'TSU');
INSERT INTO carrera VALUES(null, 'Ingeniería en Mantenimiento Industrial', 'Ingeniería');
INSERT INTO carrera VALUES(null, 'Ingeniería en Mecatrónica', 'Ingeniería');
INSERT INTO carrera VALUES(null, 'Ingeniería Industrial', 'Ingeniería');
INSERT INTO carrera VALUES(null, 'Ingeniería en Nanotecnología', 'Ingeniería');
INSERT INTO carrera VALUES(null, 'Ingeniería en Diseño Textil y Moda', 'Ingeniería');
INSERT INTO carrera VALUES(null, 'Ingeniería en Desarrollo y Gestión de Software', 'Ingeniería');
INSERT INTO carrera VALUES(null, 'Licenciatura en Diseño Digital', 'Licenciatura');
INSERT INTO carrera VALUES(null, 'Ingeniería en Redes Inteligentes y Ciberseguridad', 'Ingeniería');
INSERT INTO carrera VALUES(null, 'Licenciatura en Innovación de Negocios y Mercadotecnia', 'Licenciatura');
INSERT INTO carrera VALUES(null, 'Licenciatura en Gestión de Capital Humano', 'Licenciatura');
INSERT INTO carrera VALUES(null, 'Licenciatura en Gestión del Bienestar', 'Licenciatura');
INSERT INTO carrera VALUES(null, 'Licenciatura en Terapia Física', 'Licenciatura');




-- Informacion para la tabla de tipo_usuario
-- SELECT * FROM tipo_usuario;

INSERT INTO tipo_usuario(nombre_tipo_usuario) VALUES('admin');
INSERT INTO tipo_usuario(nombre_tipo_usuario) VALUES('personal');
INSERT INTO tipo_usuario(nombre_tipo_usuario) VALUES('alumno');




-- Informacion para la tabla de tipo_usuario
-- SELECT * FROM usuario;

INSERT INTO usuario VALUES (null, null, 'Administrador', 'Principal', null, null, null, null, null, 'admin@example.com', sha2('Ejemplo123', 256), 1, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn001', 'Juan', 'Pérez', 'González', 1, 1, 'A', '0000000002', 'alumno01@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn002', 'María', 'López', 'Martínez', 7, 2, 'B', '0000000003', 'alumno02@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn003', 'Carlos', 'Hernández', 'Rodríguez', 6, 3, 'C', null, 'alumno03@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, null, 'Ana', 'García', 'Sánchez', null, null, null, '0000000005', 'personal01@example.com', sha2('Ejemplo123', 256), 2, 1, '13:00:00', NOW());
INSERT INTO usuario VALUES (null, '00000tn004', 'Luis', 'Martínez', null, 5, 5, 'B', '0000000006', 'alumno04@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn005', 'Sofía', 'Chávez', 'Torres', 1, 6, 'A', '0000000007', 'alumno05@example.com', sha2('Ejemplo123', 256), 3, 0, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn006', 'Miguel', 'Cruz', 'Flores', 5, 7, 'C', '0000000008', 'alumno06@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn007', 'Elena', 'Morales', 'Jiménez', 2, 3, 'A', null, 'alumno07@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn008', 'Diana', 'Soto', 'Ríos', 5, 6, 'A', '0000000010', 'alumno08@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn009', 'José', 'Vargas', 'Díaz', 5, 1, 'E', '0000000011', 'alumno09@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn010', 'Laura', 'Ortega', 'Castañeda', 6, 2, 'A', null, 'alumno10@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, null, 'Antonio', 'Mendoza', 'Ruiz', null, null, null, '0000000013', 'personal02@example.com', sha2('Ejemplo123', 256), 2, 1, '14:00:00', NOW());
INSERT INTO usuario VALUES (null, null, 'Gabriela', 'Mejía', 'Ramos', null, null, null, '0000000014', 'personal03@example.com', sha2('Ejemplo123', 256), 2, 0, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn011', 'Fernando', 'Núñez', 'Silva', 6, 5, 'D', '0000000015', 'alumno11@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn012', 'Patricia', 'Romero', 'Gutiérrez', 2, 4, 'E', '0000000016', 'alumno12@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, '00000tn013', 'Ricardo', 'Castillo', 'Hernández', 5, 3, 'D', '0000000017', 'alumno13@example.com', sha2('Ejemplo123', 256), 3, 1, null, NOW());
INSERT INTO usuario VALUES (null, null, 'Roberto', 'Lima', 'Campos', null, null, null, '0000000018', 'personal04@example.com', sha2('Ejemplo123', 256), 2, 1, '12:00:00', NOW());
INSERT INTO usuario VALUES (null, null, 'Marta', 'Nava', 'Ortiz', null, null, null, '0000000019', 'personal05@example.com', sha2('Ejemplo123', 256), 2, 1, '11:00:00', NOW());




-- Informacion para la tabla de codigo_recuperacion
-- SELECT * FROM codigo_recuperacion;

INSERT INTO codigo_recuperacion VALUES(null, 3, NOW(), 434302);
INSERT INTO codigo_recuperacion VALUES(null, 2, NOW(), 645622);
INSERT INTO codigo_recuperacion VALUES(null, 6, NOW(), 565675);
INSERT INTO codigo_recuperacion VALUES(null, 8, NOW(), 234556);
INSERT INTO codigo_recuperacion VALUES(null, 4, NOW(), 565463);
INSERT INTO codigo_recuperacion VALUES(null, 7, NOW(), 456323);
INSERT INTO codigo_recuperacion VALUES(null, 12, NOW(), 123456);
INSERT INTO codigo_recuperacion VALUES(null, 15, NOW(), 565235);




-- Informacion para la tabla de estatus_tramite
-- SELECT * FROM estatus_cita;
INSERT INTO estatus_cita VALUES(null, 'Cancelada');
INSERT INTO estatus_cita VALUES(null, 'En proceso');
INSERT INTO estatus_cita VALUES(null, 'Completada');




-- Informacion para la tabla de tramite
-- SELECT * FROM tramite;

INSERT INTO tramite (tipo_tramite) VALUES 
('Constancia simple');
INSERT INTO tramite (tipo_tramite) VALUES
('Constancia de tramite de titulacion');
INSERT INTO tramite (tipo_tramite) VALUES
('Constancia con calificaciones');
INSERT INTO tramite (tipo_tramite) VALUES
('Constancia con numero de seguro social');
INSERT INTO tramite (tipo_tramite) VALUES
('Constancia con numero de titulacion');
INSERT INTO tramite (tipo_tramite) VALUES
('Constancia parcial');



-- Informacion para la tabla de documentos requeridos
-- SELECT * FROM documento_requerido;

INSERT INTO documento_requerido(nombre_documento) VALUES('Credencial de elector');
INSERT INTO documento_requerido(nombre_documento) VALUES('Credencial de escolar');
INSERT INTO documento_requerido(nombre_documento) VALUES('Acta de nacimiento');
INSERT INTO documento_requerido(nombre_documento) VALUES('Certificado de estudios de preparatoria');
INSERT INTO documento_requerido(nombre_documento) VALUES('Voucher de pago');



-- Informacion para la tabla de interseccion entre documentos requeridos y tramite
-- SELECT * FROM tramite_has_documento_requerido;

INSERT INTO tramite_has_documento_requerido VALUES (1, 2);
INSERT INTO tramite_has_documento_requerido VALUES (1, 3);
INSERT INTO tramite_has_documento_requerido VALUES (1, 5);
INSERT INTO tramite_has_documento_requerido VALUES (2, 1);
INSERT INTO tramite_has_documento_requerido VALUES (2, 5);



-- Informacion para la tabla de ventanillas
-- SELECT * FROM ventanilla;

INSERT INTO ventanilla (numero_ventanilla, hora_inicio_servicio, hora_fin_servicio, id_administrador) VALUES
(1, '08:00:00', '14:00:00',5);
INSERT INTO ventanilla (numero_ventanilla, hora_inicio_servicio, hora_fin_servicio, id_administrador) VALUES
(2, '09:00:00', '15:00:00',13);
INSERT INTO ventanilla (numero_ventanilla, hora_inicio_servicio, hora_fin_servicio, id_administrador) VALUES
(3, '10:00:00', '16:00:00', null);




-- Informacion para la tabla de estatus_tramite
-- SELECT * FROM estatus_cita;
INSERT INTO estatus_documento VALUES(null, 'Rechazados'); -- Cuando los documentos y el voucher fueron rechazados
INSERT INTO estatus_documento VALUES(null, 'Aprobados');  -- Cuando los documentos y el voucher fueron aceptados
INSERT INTO estatus_documento VALUES(null, 'Por revisar'); -- Cuando se acaba de agendar la cita y no se a revisado
INSERT INTO estatus_documento VALUES(null, 'Pendientes'); -- Cuando el estudiante adjunto nuevo voucher y documentos




-- Informacion para la tabla de citas
-- SELECT * FROM cita;

INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(2, 1, NOW(), '2024-07-01', '10:30:00', 1, 3, 1, 'No se ve bien el acta de nacimiento', 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(2, 2, NOW(), '2024-07-02', '11:30:00', 2, 3, 2, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(3, 3, NOW(), '2024-07-03', '12:30:00', 3, 3, 3, null, 2);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(4, 1, NOW(), '2024-07-04', '13:00:00', 4, 3, 1, 'INE no válido', 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(4, 2, NOW(), '2024-08-10', '13:00:00', 5, 2, 3, null, 3);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(4, 3, NOW(), '2024-12-11', '12:00:00', 5, 1, 2, null, 3);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(4, 1, NOW(), '2024-12-10', '15:00:00', 3, 2, 3, null, 3);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(6, 1, NOW(), '2024-12-11', '13:30:00', 5, 2, 2, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(6, 2, NOW(), '2024-07-05', '14:00:00', 5, 3, 3, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(7, 1, NOW(), '2024-07-06', '10:00:00', 6, 3, 3, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(9, 3, NOW(), '2024-07-07', '15:00:00', 1, 3, 3, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(8, 1, NOW(), '2024-07-08', '08:00:00', 2, 3, 1, 'INE expirado', 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(9, 2, NOW(), '2024-07-09', '09:00:00', 3, 3, 2, null, 2);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(10, 3, NOW(), '2024-07-10', '10:00:00', 4, 3, 3, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(11, 1, NOW(), '2024-07-11', '11:30:00', 5, 3, 2, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(12, 2, NOW(), '2024-07-12', '12:00:00', 6, 3, 2, null, 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(15, 3, NOW(), '2024-07-13', '13:00:00', 1, 3, 3, null, 2);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(16, 1, NOW(), '2024-07-14', '09:00:00', 2, 3, 1, 'Acta de nacimiento no válida', 1);
INSERT INTO cita (id_usuario, ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, id_tramite, id_estatus_cita, id_estatus_documento, observacion, pago_cita) VALUES
(17, 2, NOW(), '2024-07-15', '13:00:00', 3, 3, 2, null, 2);





-- Informacion para la tabla de documentos_estudiantes
-- SELECT * FROM documento_estudiante;

INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(1, 'constancia_inscripcion_1.pdf', 'constancia_inscripcion_1.pdf', 1);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(1, 'constancia_no_adeudo_2.pdf', 'constancia_no_adeudo_2.pdf', 2);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(2, 'ine_3.pdf', 'ine_3.pdf', 3);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(2, 'certificado_estudios_4.pdf', 'certificado_estudios_4.pdf', 4);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(3, 'constancia_estudios_5.pdf', 'constancia_estudios_5.pdf', 5);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(3, 'credencial_escolar_6.pdf', 'credencial_escolar_6.pdf', 6);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(3, 'constancia_inscripcion_1.pdf', 'constancia_inscripcion_1.pdf', 7);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(2, 'constancia_no_adeudo_2.pdf', 'constancia_no_adeudo_2.pdf', 8);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(3, 'ine_3.pdf', 'ine_3.pdf', 9);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(3, 'certificado_estudios_4.pdf', 'certificado_estudios_4.pdf', 10);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(1, 'constancia_estudios_5.pdf', 'constancia_estudios_5.pdf', 11);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(3, 'credencial_escolar_6.pdf', 'credencial_escolar_6.pdf', 12);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(2, 'constancia_inscripcion_1.pdf' ,'constancia_inscripcion_1.pdf', 13);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(1, 'constancia_no_adeudo_2.pdf', 'constancia_no_adeudo_2.pdf', 14);
INSERT INTO documento_estudiante (id_tipo_documento, nombre_documento, direccion, id_cita) VALUES
(3, 'ine_3.pdf', 'ine_3.pdf', 15);

