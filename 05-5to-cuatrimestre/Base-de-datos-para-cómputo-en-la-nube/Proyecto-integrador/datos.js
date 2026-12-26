// Datos de ejemplo del registro de animales.
// Se ejecuta con: mongosh "mongodb://localhost:27017/zoologico" datos.js
// Borra lo que haya en las cuatro colecciones y las vuelve a llenar.

db.animales.deleteMany({});
db.especies.deleteMany({});
db.imagenes.deleteMany({});
db.usuarios.deleteMany({});

const especies = db.especies.insertMany([
  { nombreComun: "Oso panda", nombreCientifico: "Ailuropoda melanoleuca", genero: "Ailuropoda", familia: "Ursidae", orden: "Carnivora", esperanzaVida: 20 },
  { nombreComun: "Jaguar", nombreCientifico: "Panthera onca", genero: "Panthera", familia: "Felidae", orden: "Carnivora", esperanzaVida: 15 },
  { nombreComun: "Ajolote", nombreCientifico: "Ambystoma mexicanum", genero: "Ambystoma", familia: "Ambystomatidae", orden: "Caudata", esperanzaVida: 12 },
  { nombreComun: "Guacamaya roja", nombreCientifico: "Ara macao", genero: "Ara", familia: "Psittacidae", orden: "Psittaciformes", esperanzaVida: 50 },
  { nombreComun: "Tortuga blanca", nombreCientifico: "Chelonia mydas", genero: "Chelonia", familia: "Cheloniidae", orden: "Testudines", esperanzaVida: 70 },
]).insertedIds;

// Cada animal guarda solo el _id de su especie, igual que lo hace la API
function animal(nombre, sexo, fecha, peso, altura, especie, descripcion) {
  return {
    nombre,
    sexo,
    fechaNacimiento: new Date(fecha + "T12:00:00Z"),
    peso,
    altura,
    descripcion,
    estado: true,
    especie: { _id: especies[especie] },
  };
}

db.animales.insertMany([
  animal("Bambú", "M", "2018-03-12", 105.5, 0.8, 0, "Pasa la mayor parte del día comiendo."),
  animal("Mei", "F", "2020-07-01", 92, 0.75, 0, "Le gusta trepar a los árboles."),
  animal("Balam", "M", "2017-11-23", 88.4, 0.7, 1, "Nada todas las mañanas en su estanque."),
  animal("Ixchel", "F", "2019-05-30", 61.2, 0.65, 1, "Es tímida cuando hay muchos visitantes."),
  animal("Xolo", "M", "2022-01-15", 0.2, 0.04, 2, "Vive en un acuario con agua fría."),
  animal("Kin", "M", "2015-09-08", 1.1, 0.85, 3, "Imita el sonido de los silbatos."),
  animal("Coral", "F", "2009-04-19", 130, 0.45, 4, "Llegó de un centro de rescate."),
]);

// La contraseña es hola123, cifrada con BCrypt
db.usuarios.insertOne({
  nombre: "Ana López",
  correo: "ana@ejemplo.com",
  contrasena: "$2a$10$UYeHofY5p4MJNbYZORFUkuk48n64XeECQiCjWZ4RYDr0KumIq6lh2",
});

print("Especies:", db.especies.countDocuments());
print("Animales:", db.animales.countDocuments());
print("Usuarios:", db.usuarios.countDocuments());
