package com.example.service_client.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.service_client.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}