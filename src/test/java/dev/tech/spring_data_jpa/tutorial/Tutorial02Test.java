package dev.tech.spring_data_jpa.tutorial;


import dev.tech.spring_data_jpa.item.Item;
import dev.tech.spring_data_jpa.item.ItemRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class Tutorial02Test {
    private static final String ITEM_NOME = "Impressora";
    private static final String ITEM_DESCRICAO = "Epson LX300";

    @Autowired
    private ItemRepository itemRepository;

    @Test
    void criarItem() {
        Item item = this.mockCriarItem();
        var itemDoRepositorio = itemRepository.save(item);
        assertNotNull(itemDoRepositorio.getId());
    }

    @Test
    void alterarItem() {
        Item item = this.mockCriarItem();
        itemRepository.save(item);

        String nomeAtualizado = item.getNome() + " atualizado";
        itemRepository.findById(item.getId())
                .ifPresent(itemParaAtualizar -> {
                    itemParaAtualizar.setNome(nomeAtualizado);
                    itemRepository.save(itemParaAtualizar);
                });

        itemRepository.findById(item.getId())
                .ifPresentOrElse(itemParaVerificar -> {
                    assertEquals(nomeAtualizado, itemParaVerificar.getNome());
                }, Assertions::fail);
    }

    private Item mockCriarItem() {
        var item = new Item();
        item.setNome(ITEM_NOME);
        item.setDescricao(ITEM_DESCRICAO);

        return item;
    }
}
