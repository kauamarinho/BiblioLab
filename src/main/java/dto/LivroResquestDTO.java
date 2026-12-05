package dto;

//DTO é o formato dos dados que entram e saem da API.
// Não expor a entidade evita vazar campos internos e permite mudar o banco sem quebrar a API.

public record LivroResquestDTO(
        String titulo,
        String autor,
        String isbn,
        Integer anoPublicao) {
}
