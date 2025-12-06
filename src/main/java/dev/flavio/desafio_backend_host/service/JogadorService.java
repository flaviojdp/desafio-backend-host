package dev.flavio.desafio_backend_host.service;

import dev.flavio.desafio_backend_host.model.GrupoCodinome;
import dev.flavio.desafio_backend_host.model.Jogador;
import dev.flavio.desafio_backend_host.repository.JogadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogadorService {

    private final JogadorRepository jogadorRepository;
    private final CodinomeService codinomeService;

    public JogadorService(JogadorRepository jogadorRepository, CodinomeService codinomeService) {
        this.jogadorRepository = jogadorRepository;
        this.codinomeService = codinomeService;
    }

    public void registrarJogador(Jogador jogador) throws Exception {
        var novoCodinome = codinomeService.gerarCodinomeDisponivel(jogador.grupoCodinome(), codinomesEmUso(jogador.grupoCodinome()));
        var novoJogador = new Jogador(jogador.nome(), jogador.email(), jogador.telefone(), novoCodinome, jogador.grupoCodinome());
        jogadorRepository.salvar(novoJogador);
    }

    private List<String> codinomesEmUso(final GrupoCodinome grupoCodinome) {
        return jogadorRepository.listarCodinomesPorGrupo(grupoCodinome);
    }

    public List<Jogador> listarJogadores(){
        return jogadorRepository.listarJogadores();
    }
}
