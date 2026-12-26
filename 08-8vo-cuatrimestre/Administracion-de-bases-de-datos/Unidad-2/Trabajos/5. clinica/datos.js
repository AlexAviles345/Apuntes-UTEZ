// Se ejecuta con:  mongosh clinica_jueves datos.js
db.pacientes.insertMany([
  { nombre: "Mariana", apellido: "López", edad: 8, sexo: "F", telefono: "7771234501", nacionalidad: "Mexicana", alergias: ["Penicilina"], fecha_registro: new Date("2026-03-01") },
  { nombre: "Santiago", apellido: "Ramírez", edad: 11, sexo: "M", telefono: "7771234502", nacionalidad: "Mexicana", alergias: [], fecha_registro: new Date("2026-03-02") },
  { nombre: "Emily", apellido: "Johnson", edad: 6, sexo: "F", telefono: "7771234503", nacionalidad: "Canadiense", alergias: ["Polvo"], fecha_registro: new Date("2026-03-02") },
  { nombre: "Diego", apellido: "Torres", edad: 9, sexo: "M", telefono: "7771234504", nacionalidad: "Mexicana", alergias: ["Ibuprofeno"], fecha_registro: new Date("2026-03-03") },
  { nombre: "Valeria", apellido: "Martínez", edad: 12, sexo: "F", telefono: "7771234505", nacionalidad: "Mexicana", alergias: [], fecha_registro: new Date("2026-03-04") }
]);

db.medicos.insertMany([
  { nombre: "Laura", apellido: "Hernández", especialidad: "Pediatría", telefono: "7772001001", nacionalidad: "Mexicana", cedula: "PED123456" },
  { nombre: "Carlos", apellido: "Mendoza", especialidad: "Medicina General", telefono: "7772001002", nacionalidad: "Mexicana", cedula: "MG123456" },
  { nombre: "Andrea", apellido: "Smith", especialidad: "Neonatología", telefono: "7772001003", nacionalidad: "Estadounidense", cedula: "NEO123456" }
]);

db.citas.insertMany([
  { paciente: "Mariana López", medico: "Laura Hernández", especialidad: "Pediatría", fecha_cita: new Date("2026-03-10T15:00:00Z"), estatus: "Programada", consultorio: 1 },
  { paciente: "Santiago Ramírez", medico: "Carlos Mendoza", especialidad: "Medicina General", fecha_cita: new Date("2026-03-10T16:00:00Z"), estatus: "Confirmada", consultorio: 2 },
  { paciente: "Emily Johnson", medico: "Laura Hernández", especialidad: "Pediatría", fecha_cita: new Date("2026-03-11T17:30:00Z"), estatus: "Programada", consultorio: 1 },
  { paciente: "Diego Torres", medico: "Andrea Smith", especialidad: "Neonatología", fecha_cita: new Date("2026-03-11T14:00:00Z"), estatus: "Atendida", consultorio: 3 },
  { paciente: "Valeria Martínez", medico: "Carlos Mendoza", especialidad: "Medicina General", fecha_cita: new Date("2026-03-12T19:00:00Z"), estatus: "Cancelada", consultorio: 2 }
]);

db.medicamentos.insertMany([
  { nombre: "Ibuprofeno pediátrico" },
  { nombre: "Paracetamol pediátrico" }
]);
