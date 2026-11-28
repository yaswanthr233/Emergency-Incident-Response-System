package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.entity.Response;

public interface ResponseRepository
        extends JpaRepository<Response, Long> {
}