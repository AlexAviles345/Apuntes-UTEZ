package utez.edu.mx.paqueteria.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

// Funciona para decirle a spring que esa clase de java va a funcionar como archivo de configuracion
@Configuration
public class DBConnection {

    // Nombrar clases: TowerCase
    // Nombrar metodos y variables: camelCase
    // Nombrar variables / BD: snake_case
    // 1.- Programar -  CONSTANTES: SNAKE_CASE
    // 2.- Bases de datos: snake_case

    @Value("${db.url}") // ${} -> .propierties
    private String DB_URL;

    @Value("${db.name}")
    private String DB_NAME;

    @Value("${db.username}")
    private String DB_USERNAME;

    @Value("${db.password}")
    private String DB_PASSWORD;

    // Con la anotacion bean dice que es lo que se va a configurar
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver"); // Recordar como se configura el driver, el que no tiene cj esta obsoleto
        dataSource.setUrl(DB_URL + "/" + DB_NAME);
        dataSource.setUsername(DB_USERNAME);
        dataSource.setPassword(DB_PASSWORD);

        return dataSource;
    }
}
