package com.escuela.api.entity;

import jakarta.persistence.*;

@Entity
@Table( name = "address")
//Etiquetas de lombok por si acaso
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class AddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String street;
    private Integer cp;
    private String city;

    public AddressEntity() {
    }

    public AddressEntity(Long id, String street, Integer cp, String city) {
        this.id = id;
        this.street = street;
        this.cp = cp;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public Integer getCp() {
        return cp;
    }

    public void setCp(Integer cp) {
        this.cp = cp;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
