USE gestion_citas;

-- Procedimiento almacenado para obtener la informacion de todas las citas del personal administrativo
DELIMITER //
CREATE PROCEDURE listStaffAppointment(IN id_admin_ventanilla INT, IN estado_cita VARCHAR(45))
BEGIN
	SELECT c.id_cita, t.tipo_tramite, c.fecha_cita, c.hora_cita, ec.descripcion, c.pago_cita, 
    et1.descripcion AS descripcion_documentos, et2.descripcion AS descripcion_voucher FROM cita c 
	INNER JOIN ventanilla v ON c.ventanilla_numero_ventanilla = v.numero_ventanilla 
	INNER JOIN estatus_cita ec ON c.id_estatus_cita = ec.id_estatus_cita
	INNER JOIN tramite t ON c.id_tramite = t.id_tramite
	LEFT JOIN estatus_documento et1 ON c.id_estatus_documento = et1.id_estatus_documento
	LEFT JOIN estatus_documento et2 ON c.pago_cita = et2.id_estatus_documento
	WHERE ec.descripcion = estado_cita AND v.id_administrador = id_admin_ventanilla
	ORDER BY c.fecha_cita ASC, c.hora_cita ASC;
END //
DELIMITER ;

-- CALL listStaffAppointment(5, 'En proceso');



-- Trigger que sirve para guardar la informacion cada vez que se actualiza el administrador de la ventanilla
DELIMITER //
CREATE TRIGGER update_after_ventanilla
AFTER UPDATE ON ventanilla
FOR EACH ROW 
BEGIN
	INSERT INTO ventanilla_audit(numero_ventanilla, old_id_administrador, new_id_administrador, action, action_date)
		VALUES(NEW.numero_ventanilla, OLD.id_administrador, NEW.id_administrador, 'UPDATE', NOW());
END //
DELIMITER ;

