package com.example.demo.modules.employee;

import com.example.demo.utils.CustomResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private CustomResponseEntity response;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private CustomResponseEntity customResponseEntity;

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll() {
        List<Employee> list = employeeRepository.findAll();

        return (list != null) ? response.get200Response("Consulta exitosa", list) : response.get404Response();
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id) {
        Employee employee = employeeRepository.findById(id);

        return (employee != null) ? response.get200Response("Consulta exitosa", employee) : response.get404Response();
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Employee employee) {
        try{
            employee.setStatus(true);

            employee.setDate(new Date().toString());
            employeeRepository.save(employee);
            return customResponseEntity.get200Response("Registro exitoso", null);
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            return customResponseEntity.get400Response();
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> update(Employee employee) {
        Employee found = employeeRepository.findById(employee.getId());
        if (found == null) {
            return customResponseEntity.get404Response();
        } else {
            try {
                employeeRepository.save(employee);
                return customResponseEntity.get201Response("Actualizacion exitosa");
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
                return customResponseEntity.get400Response();
            }
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> deleteById(Employee employee) {

        if(employeeRepository.findById(employee.getId()) == null) {
            return customResponseEntity.get404Response();
        } else {
            try {

                employeeRepository.deleteById(employee.getId());
                return customResponseEntity.get200Response("Eliminacion exitosa", null);

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
                return customResponseEntity.get400Response();
            }
        }
    }


}
