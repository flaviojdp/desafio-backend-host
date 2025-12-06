package dev.flavio.desafio_backend_host.model;

public record Jogador(
        String nome,
        String email,
        String telefone,
        String codinome,
        GrupoCodinome grupoCodinome
) {
}
