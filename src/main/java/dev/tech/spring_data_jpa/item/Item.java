package dev.tech.spring_data_jpa.item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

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
    @OneToOne
    private QrCode qrCode;
}
