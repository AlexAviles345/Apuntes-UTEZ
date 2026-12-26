package com.escuela.api.services;

import com.escuela.api.entity.AddressEntity;
import com.escuela.api.entity.StudentEntity;
import com.escuela.api.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {
    @Autowired
    private AddressRepository addressRepository;

    public List<AddressEntity> findAll() {
        return this.addressRepository.findAll();
    }

    public AddressEntity saveAddress(AddressEntity address) {
        AddressEntity addressSaved = this.addressRepository.save(address);
        return addressSaved;
    }
}
