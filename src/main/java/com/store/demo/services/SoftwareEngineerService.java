package com.store.demo.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.store.demo.entities.SoftwareEngineer;
import com.store.demo.repositories.SoftwareEngineerRepository;

@Service
public class SoftwareEngineerService {
    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(
        SoftwareEngineerRepository softwareEngineerRepository
    ) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineer> getAllSoftwareEngineers() {
        return softwareEngineerRepository.findAll().stream().toList();
    }
//find SE by id
    public SoftwareEngineer getSoftwareEngineerById(Integer id) {
        return softwareEngineerRepository.findById(id).orElseThrow(
            () -> new ResponseStatusException (HttpStatus.NOT_FOUND, "Software Engineer with id " + id + " not found"));
    }   

    public SoftwareEngineer createSoftwareEngineer(SoftwareEngineer engineer) {
        return softwareEngineerRepository.save(engineer);
    }
}
