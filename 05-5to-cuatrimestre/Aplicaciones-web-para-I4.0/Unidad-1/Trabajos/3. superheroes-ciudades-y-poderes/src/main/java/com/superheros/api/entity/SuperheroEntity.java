package com.superheros.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "superheroes")
//@Data // Implementa los metodos getter y setter
//@AllArgsConstructor // Sirve para implementar un controlador con todos los atributos
//@NoArgsConstructor // Sirve para implementar un constructor vacio
public class SuperheroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

   
    @Column(name = "name")
    private String name;

    @Column(name = "real_name")
    private String realName;


//    @Column(name = "power", nullable = false)
//    private double power;

    @ManyToOne
    @JoinColumn(name = "super_power_id")
    private SuperPowerEntity superPower;

    @ManyToOne
    @JoinColumn(name = "city_id")
    private CityEntity city;

    public SuperheroEntity() {
    }

    public SuperheroEntity(Long id, String name, String realName, SuperPowerEntity superPower, CityEntity city) {
        this.id = id;
        this.name = name;
        this.realName = realName;
        this.superPower = superPower;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public SuperPowerEntity getSuperPower() {
        return superPower;
    }

    public void setSuperPower(SuperPowerEntity superPower) {
        this.superPower = superPower;
    }

    public CityEntity getCity() {
        return city;
    }

    public void setCity(CityEntity city) {
        this.city = city;
    }
}