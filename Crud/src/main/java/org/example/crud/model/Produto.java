package org.example.crud.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;
    private String descricao;
    private Double preco;
    @ManyToOne
    @JoinColumn(name = "categoria_id") // Nome da coluna que será criada no banco
    private Categoria categoria;

}
