package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.hospitaldao.HospitalDAO;
import com.nit.model.Hospital;

@Service
public class HospitalService {

    @Autowired
    private HospitalDAO repository;

    public List<Hospital> getHospitals(String city1, String city2, String city3) {
        return repository.getHospitals(city1, city2, city3);
    }
}