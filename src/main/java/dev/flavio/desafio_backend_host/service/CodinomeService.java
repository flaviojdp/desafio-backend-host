package dev.flavio.desafio_backend_host.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import dev.flavio.desafio_backend_host.model.GrupoCodinome;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CodinomeService {
    private final CodinomeRepositoryFactory codinomeRepositoryFactory;

    public CodinomeService(CodinomeRepositoryFactory codinomeRepositoryFactory) {
        this.codinomeRepositoryFactory = codinomeRepositoryFactory;
    }

    public String gerarCodinomeDisponivel(final GrupoCodinome grupoCodinome, final List<String> codinomesEmUso) throws Exception {
        var codinomesDisponiveis = listarCodinomesDisponiveis(grupoCodinome, codinomesEmUso);
        if (codinomesDisponiveis.isEmpty()) {
            throw new Exception("Não há mais codinomes disponíveis para o grupo " + grupoCodinome.getNome());
        }

        return sortearCodinome(codinomesDisponiveis);
    }

    private List<String> listarCodinomesDisponiveis(GrupoCodinome grupoCodinome, List<String> codinomesEmUso) throws JsonProcessingException {
        return buscarCodinome(grupoCodinome)
                .stream()
                .filter(codinome -> !codinomesEmUso.contains(codinome))
                .toList();
    }

    private List<String> buscarCodinome(GrupoCodinome grupoCodinome) throws JsonProcessingException {
        return codinomeRepositoryFactory.create(grupoCodinome)
                .listarCodinomes().getCodinomes();
    }

    private String sortearCodinome(List<String> codinomesDisponiveis) {
        return codinomesDisponiveis.get((int) (Math.random() * codinomesDisponiveis.size()));
    }

}
