package dev.tech.spring_data_jpa.item;

import dev.tech.spring_data_jpa.categoria.Categoria;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Item {
    @Id
    @GeneratedValue
    private Integer id;

    private String nome;

    private String descricao;

    // O JDBC não consegue mapear o QrCode para algum tipo compatível com o banco de dados
    // Pois QrCode é outra tabela, então o @OneToOne diz como relacionar a tabela de Item
    // Com a tabela de QrCode usando FK
    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private QrCode qrCode;

    @ManyToMany
    private Set<Categoria> categorias = new HashSet<>();
}
