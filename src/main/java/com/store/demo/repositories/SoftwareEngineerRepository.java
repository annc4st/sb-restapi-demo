package com.store.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.demo.entities.SoftwareEngineer;

public interface SoftwareEngineerRepository 
    extends JpaRepository<SoftwareEngineer, Integer> {


}
