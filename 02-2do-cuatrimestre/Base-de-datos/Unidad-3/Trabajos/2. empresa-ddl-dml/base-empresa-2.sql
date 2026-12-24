CREATE TABLE dependiente(
    id INTEGER CONSTRAINT id_pk PRIMARY KEY,
    nombre VARCHAR2(30) NOT NULL,
    sexo CHAR(1) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    relacion VARCHAR2(20) NOT NULL,
    empleado VARCHAR2(30) NOT NULL
);

CREATE TABLE departamento(
    num_departamento INTEGER CONSTRAINT num_departamento_pk PRIMARY KEY,
    nombre VARCHAR2(30) NOT NULL,
    admin VARCHAR2(30)
);

CREATE TABLE ubicacion(
    id_ubi INTEGER CONSTRAINT id_ubi_pk PRIMARY KEY,
    region VARCHAR2(30),
    comunidad VARCHAR2(30)
);
