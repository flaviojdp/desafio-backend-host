package dev.flavio.desafio_backend_host.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.flavio.desafio_backend_host.model.GrupoCodinome;
import dev.flavio.desafio_backend_host.web.CodinomeDTO;
import dev.flavio.desafio_backend_host.web.VingadoresDTO;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

@Repository
public class VingadoresRepository implements CodinomeRepository {
    @Override
    public CodinomeDTO listarCodinomes() throws JsonProcessingException {
        var codinomes = RestClient.builder()
                .baseUrl(GrupoCodinome.VINGADORES.getUri())
                .build()
                .get()
                .retrieve()
                .body(String.class);
        var objectMapper = new ObjectMapper();
        return objectMapper.readValue(codinomes, VingadoresDTO.class);
    }
}
