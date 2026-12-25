package com.example.demo.utils;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

//@Configuration
public class DataSourceConfiguration {

    //@Bean
    public DataSource sourceData(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/examenalex");
        dataSource.setUsername("tu_usuario");
        dataSource.setPassword("tu_contraseña");

        return dataSource;
    }
}
