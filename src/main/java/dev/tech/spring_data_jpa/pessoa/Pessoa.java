package dev.tech.spring_data_jpa.pessoa;

import dev.tech.spring_data_jpa.item.Item;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Pessoa {

    @Id
    @GeneratedValue
    private Integer id;

    private String nome;

    private String email;

    // One to many sozinho usa uma tabela intermediária contendo
    // o id da pessoa e o id do item correspondente
    @OneToMany
    private Set<Item> items = new HashSet<>();
}

