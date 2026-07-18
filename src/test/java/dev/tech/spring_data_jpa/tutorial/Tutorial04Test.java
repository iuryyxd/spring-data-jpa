package dev.tech.spring_data_jpa.tutorial;

import dev.tech.spring_data_jpa.item.Item;
import dev.tech.spring_data_jpa.item.ItemRepository;
import dev.tech.spring_data_jpa.pessoa.Pessoa;
import dev.tech.spring_data_jpa.pessoa.PessoaRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
public class Tutorial04Test {

    private static final String ITEM_NOME = "Sony Walkman";
    private static final String PESSOA_NOME = "João";
    private static final String PESSOA_EMAIL = "joao@email.com.br";

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Test
    @Transactional // não é recomendado colocar sempre, mas por enquanto será usado - ele detecta no código quando é necessário
    // fazer uma chamada para outra tabela do banco de dados
    void salvarPessoaComItem() {
        Item item = new Item();
        item.setNome(ITEM_NOME);

        itemRepository.save(item);

        Pessoa pessoa = new Pessoa();
        pessoa.setNome(PESSOA_NOME);
        pessoa.setEmail(PESSOA_EMAIL);

        pessoa.getItems().add(item);
        pessoaRepository.save(pessoa);

        // Por padrão o findById só retorna os dados da entidade em si
        // Ela não traz os dados das outras entidades que estão relacionadas
        pessoaRepository.findById(pessoa.getId())
                .ifPresentOrElse(pessoaDoRepositorio -> {
                    assertEquals(PESSOA_NOME, pessoaDoRepositorio.getNome());
                    assertEquals(PESSOA_EMAIL, pessoaDoRepositorio.getEmail());
                    assertEquals(1, pessoaDoRepositorio.getItems().size());

                    var itemDaPessoa = pessoaDoRepositorio.getItems().stream().findFirst().orElseThrow();
                    assertEquals(ITEM_NOME, itemDaPessoa.getNome());
                }, Assertions::fail);
    }
}
