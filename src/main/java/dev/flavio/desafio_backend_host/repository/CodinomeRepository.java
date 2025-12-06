package dev.flavio.desafio_backend_host.repository;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;

public interface CodinomeRepository {
    List<String> listarCodinomes() throws JsonProcessingException;
}
