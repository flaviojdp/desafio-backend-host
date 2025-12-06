package dev.flavio.desafio_backend_host.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import dev.flavio.desafio_backend_host.web.CodinomeDTO;

import java.util.List;

public interface CodinomeRepository {
    CodinomeDTO listarCodinomes() throws JsonProcessingException;
}
