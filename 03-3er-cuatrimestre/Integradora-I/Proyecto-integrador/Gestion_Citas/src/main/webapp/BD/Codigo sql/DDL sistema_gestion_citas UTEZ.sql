-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema gestion_citas
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema gestion_citas
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `gestion_citas` DEFAULT CHARACTER SET utf8 ;
USE `gestion_citas` ;

-- -----------------------------------------------------
-- Table `gestion_citas`.`carrera`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`carrera` (
  `id_carrera` INT NOT NULL AUTO_INCREMENT,
  `nombre_carrera` VARCHAR(100) NOT NULL,
  `tipo_carrera` VARCHAR(15) NOT NULL,
  PRIMARY KEY (`id_carrera`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`tipo_usuario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`tipo_usuario` (
  `id_tipo_usuario` INT NOT NULL AUTO_INCREMENT,
  `nombre_tipo_usuario` VARCHAR(15) NOT NULL,
  PRIMARY KEY (`id_tipo_usuario`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`usuario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`usuario` (
  `id_usuario` INT NOT NULL AUTO_INCREMENT,
  `matricula` VARCHAR(10) NULL,
  `nombre` VARCHAR(45) NOT NULL,
  `apellido_paterno` VARCHAR(45) NOT NULL,
  `apellido_materno` VARCHAR(45) NULL,
  `id_carrera` INT NULL,
  `cuatrimestre` INT NULL,
  `grupo` CHAR(1) NULL,
  `numero_telefono` VARCHAR(10) NULL,
  `correo_electronico` VARCHAR(45) NOT NULL,
  `contraseña` VARCHAR(256) NOT NULL,
  `id_tipo_usuario` INT NOT NULL,
  `estado` TINYINT NULL,
  `hora_descanso_personal` TIME NULL,
  `fecha_creacion` DATETIME NOT NULL,
  INDEX `carrera_idx` (`id_carrera` ASC) VISIBLE,
  PRIMARY KEY (`id_usuario`),
  INDEX `fk_usuarios_tipo_usuario1_idx` (`id_tipo_usuario` ASC) VISIBLE,
  UNIQUE INDEX `correo_electronico_UNIQUE` (`correo_electronico` ASC) VISIBLE,
  CONSTRAINT `fk_carrera`
    FOREIGN KEY (`id_carrera`)
    REFERENCES `gestion_citas`.`carrera` (`id_carrera`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_usuarios_tipo_usuario1`
    FOREIGN KEY (`id_tipo_usuario`)
    REFERENCES `gestion_citas`.`tipo_usuario` (`id_tipo_usuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`ventanilla`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`ventanilla` (
  `numero_ventanilla` INT NOT NULL AUTO_INCREMENT,
  `hora_inicio_servicio` TIME NOT NULL,
  `hora_fin_servicio` TIME NOT NULL,
  `id_administrador` INT NULL,
  PRIMARY KEY (`numero_ventanilla`),
  INDEX `fk_ventanilla_usuario1_idx` (`id_administrador` ASC) VISIBLE,
  CONSTRAINT `fk_ventanilla_usuario1`
    FOREIGN KEY (`id_administrador`)
    REFERENCES `gestion_citas`.`usuario` (`id_usuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`tramite`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`tramite` (
  `id_tramite` INT NOT NULL AUTO_INCREMENT,
  `tipo_tramite` VARCHAR(50) NOT NULL,
  PRIMARY KEY (`id_tramite`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`estatus_cita`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`estatus_cita` (
  `id_estatus_cita` TINYINT NOT NULL AUTO_INCREMENT,
  `descripcion` VARCHAR(20) NOT NULL,
  PRIMARY KEY (`id_estatus_cita`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`estatus_documento`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`estatus_documento` (
  `id_estatus_documento` TINYINT NOT NULL AUTO_INCREMENT,
  `descripcion` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id_estatus_documento`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`cita`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`cita` (
  `id_cita` INT NOT NULL AUTO_INCREMENT,
  `id_tramite` INT NOT NULL,
  `id_usuario` INT NOT NULL,
  `ventanilla_numero_ventanilla` INT NOT NULL,
  `fecha_creacion` DATETIME NOT NULL,
  `fecha_cita` DATE NOT NULL,
  `hora_cita` TIME NOT NULL,
  `id_estatus_cita` TINYINT NOT NULL,
  `id_estatus_documento` TINYINT NOT NULL,
  `observacion` VARCHAR(300) NULL,
  `pago_cita` TINYINT NOT NULL,
  PRIMARY KEY (`id_cita`),
  INDEX `fk_ventanilla_idx` (`ventanilla_numero_ventanilla` ASC) VISIBLE,
  INDEX `fk_estudiante_idx` (`id_usuario` ASC) VISIBLE,
  INDEX `fk_citas_tramite1_idx` (`id_tramite` ASC) VISIBLE,
  INDEX `fk_cita_estatus_cita1_idx` (`id_estatus_cita` ASC) VISIBLE,
  INDEX `fk_cita_estatus_documento1_idx` (`id_estatus_documento` ASC) VISIBLE,
  INDEX `fk_cita_estatus_documento2_idx` (`pago_cita` ASC) VISIBLE,
  CONSTRAINT `fk_ventanilla`
    FOREIGN KEY (`ventanilla_numero_ventanilla`)
    REFERENCES `gestion_citas`.`ventanilla` (`numero_ventanilla`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_estudiante`
    FOREIGN KEY (`id_usuario`)
    REFERENCES `gestion_citas`.`usuario` (`id_usuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_citas_tramite1`
    FOREIGN KEY (`id_tramite`)
    REFERENCES `gestion_citas`.`tramite` (`id_tramite`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_cita_estatus_cita1`
    FOREIGN KEY (`id_estatus_cita`)
    REFERENCES `gestion_citas`.`estatus_cita` (`id_estatus_cita`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_cita_estatus_documento1`
    FOREIGN KEY (`id_estatus_documento`)
    REFERENCES `gestion_citas`.`estatus_documento` (`id_estatus_documento`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_cita_estatus_documento2`
    FOREIGN KEY (`pago_cita`)
    REFERENCES `gestion_citas`.`estatus_documento` (`id_estatus_documento`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`documento_estudiante`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`documento_estudiante` (
  `id_documento` INT NOT NULL AUTO_INCREMENT,
  `id_tipo_documento` INT NOT NULL,
  `nombre_documento` VARCHAR(50) NOT NULL,
  `direccion` VARCHAR(250) NOT NULL,
  `id_cita` INT NOT NULL,
  PRIMARY KEY (`id_documento`),
  INDEX `fk_documentos_estudiantes_citas1_idx` (`id_cita` ASC) VISIBLE,
  CONSTRAINT `fk_documentos_estudiantes_citas1`
    FOREIGN KEY (`id_cita`)
    REFERENCES `gestion_citas`.`cita` (`id_cita`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`codigo_recuperacion`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`codigo_recuperacion` (
  `id_codigo` INT NOT NULL AUTO_INCREMENT,
  `id_usuario` INT NOT NULL,
  `fecha_codigo` DATETIME NOT NULL,
  `codigo` INT(6) NOT NULL,
  PRIMARY KEY (`id_codigo`),
  INDEX `fk_codigo_recuperacion_usuarios1_idx` (`id_usuario` ASC) VISIBLE,
  UNIQUE INDEX `id_usuario_UNIQUE` (`id_usuario` ASC) VISIBLE,
  CONSTRAINT `fk_codigo_recuperacion_usuarios1`
    FOREIGN KEY (`id_usuario`)
    REFERENCES `gestion_citas`.`usuario` (`id_usuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`documento_requerido`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`documento_requerido` (
  `id_documento_requerido` INT NOT NULL AUTO_INCREMENT,
  `nombre_documento` VARCHAR(100) NOT NULL,
  PRIMARY KEY (`id_documento_requerido`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`tramite_has_documento_requerido`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`tramite_has_documento_requerido` (
  `id_tramite` INT NOT NULL,
  `id_documento_requerido` INT NOT NULL,
  PRIMARY KEY (`id_tramite`, `id_documento_requerido`),
  INDEX `fk_tramite_has_documento_requerido_documento_requerido1_idx` (`id_documento_requerido` ASC) VISIBLE,
  INDEX `fk_tramite_has_documento_requerido_tramite1_idx` (`id_tramite` ASC) VISIBLE,
  CONSTRAINT `fk_tramite_has_documento_requerido_tramite1`
    FOREIGN KEY (`id_tramite`)
    REFERENCES `gestion_citas`.`tramite` (`id_tramite`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_tramite_has_documento_requerido_documento_requerido1`
    FOREIGN KEY (`id_documento_requerido`)
    REFERENCES `gestion_citas`.`documento_requerido` (`id_documento_requerido`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `gestion_citas`.`ventanilla_audit`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestion_citas`.`ventanilla_audit` (
  `id_audit` INT NOT NULL AUTO_INCREMENT,
  `numero_ventanilla` INT NULL,
  `old_id_administrador` INT NULL,
  `new_id_administrador` INT NULL,
  `action` VARCHAR(10) NOT NULL,
  `action_date` DATETIME NOT NULL,
  PRIMARY KEY (`id_audit`))
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
