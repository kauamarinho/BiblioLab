package com.kauamarinho.restlab.mapper;

import com.kauamarinho.restlab.dto.EnderecoDTO;
import com.kauamarinho.restlab.dto.LeitorRequestDTO;
import com.kauamarinho.restlab.dto.LeitorResponseDTO;
import com.kauamarinho.restlab.model.Endereco;
import com.kauamarinho.restlab.model.Leitor;
import org.springframework.stereotype.Component;

@Component // o Spring cria uma instância e injeta onde precisar (no LeitorService)
public class LeitorMapper {

    /// DTO que chegou na API -> entidade que vai para o banco
    public Leitor toEntity(LeitorRequestDTO dto) {
        Leitor leitor = new Leitor();
        leitor.setNome(dto.nome());
        leitor.setEmail(dto.email());
        leitor.setCpf(dto.cpf());
        leitor.setTelefone(dto.telefone());
        leitor.setEndereco(new Endereco(dto.endereco())); // usa o construtor que você criou no commit 31
        return leitor;                                    // ativo já nasce true (valor padrão na entidade)
    }

    /// entidade que veio do banco -> DTO que sai na resposta
    public LeitorResponseDTO toResponse(Leitor leitor) {
        return new LeitorResponseDTO(
                leitor.getId(),
                leitor.getNome(),
                leitor.getEmail(),
                leitor.getCpf(),
                leitor.getTelefone(),
                toEnderecoDTO(leitor.getEndereco()), // Endereco (entidade) -> EnderecoDTO
                leitor.getAtivo());
    }

    /// método auxiliar privado: só este mapper precisa dele
    private EnderecoDTO toEnderecoDTO(Endereco endereco) {
        return new EnderecoDTO(
                endereco.getLogradouro(),
                endereco.getBairro(),
                endereco.getCep(),
                endereco.getCidade(),
                endereco.getUf(),
                endereco.getNumero(),
                endereco.getComplemento());
    }
}
