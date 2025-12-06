package dev.flavio.desafio_backend_host.service;

import dev.flavio.desafio_backend_host.model.GrupoCodinome;
import dev.flavio.desafio_backend_host.repository.CodinomeRepository;
import dev.flavio.desafio_backend_host.repository.LigaDaJusticaRepository;
import dev.flavio.desafio_backend_host.repository.VingadoresRepository;
import org.springframework.stereotype.Component;

@Component
public class CodinomeRepositoryFactory {
    private final VingadoresRepository vingadoresRepository;
    private final LigaDaJusticaRepository ligaDaJusticaRepository;

    public CodinomeRepositoryFactory(VingadoresRepository vingadoresRepository, LigaDaJusticaRepository ligaDaJusticaRepository) {
        this.vingadoresRepository = vingadoresRepository;
        this.ligaDaJusticaRepository = ligaDaJusticaRepository;
    }

    public CodinomeRepository create(final GrupoCodinome grupoCodinome){
        return switch (grupoCodinome){
            case VINGADORES -> vingadoresRepository;
            case LIGA_DA_JUSTICA -> ligaDaJusticaRepository;
        };
    }
}
