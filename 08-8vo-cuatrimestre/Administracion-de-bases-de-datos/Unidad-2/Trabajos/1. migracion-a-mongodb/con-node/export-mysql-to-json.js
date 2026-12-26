const mysql = require('mysql2/promise');
const fs = require('fs-extra');
const path = require('path');

async function exportDatabase() {
  const connection = await mysql.createConnection({
    host: process.env.MYSQL_HOST,
    user: process.env.MYSQL_USER,
    password: process.env.MYSQL_PASSWORD,
    database: process.env.MYSQL_DATABASE,
    port: Number(process.env.MYSQL_PORT)
  });

  const outputDir = path.join(__dirname, 'mongo_export');
  await fs.ensureDir(outputDir);

  try {
    // Obtener todas las tablas
    const [tables] = await connection.execute("SHOW TABLES");

    for (let tableObj of tables) {
      const tableName = Object.values(tableObj)[0];
      console.log(`Exportando tabla: ${tableName}`);

      const [rows] = await connection.execute(`SELECT * FROM \`${tableName}\``);

      if (rows.length === 0) {
        console.log(`Tabla ${tableName} vacía`);
        continue;
      }

      // Transformar campos especiales si es necesario
      const transformed = rows.map(row => {
        for (let key in row) {
          if (row[key] instanceof Date) {
            row[key] = row[key].toISOString();
          }
        }
        return row;
      });

      const filePath = path.join(outputDir, `${tableName}.json`);
      await fs.writeJson(filePath, transformed, { spaces: 2 });

      console.log(`✔ Exportado: ${filePath}`);
    }

    console.log("✅ Exportación completa");
  } catch (err) {
    console.error("Error:", err);
  } finally {
    await connection.end();
  }
}

exportDatabase();
