package br.com.alura.comex.kafka;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.com.alura.comex.model.Categoria;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CategoriaMessageDTO {
    private Long id;
    private String nome;

    public CategoriaMessageDTO(Categoria categoria) {
        this.id = categoria.getId();
        this.nome = categoria.getNome();
    }

    @JsonIgnore
    public String getKey() {
        return "id:" + id;
    }
}
