package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.AssesmentResult;


@Repository
public interface AssesmentResultRepository extends JpaRepository<AssesmentResult, Long>{

}
