package dev.tech.spring_data_jpa.tutorial;

import dev.tech.spring_data_jpa.categoria.Categoria;
import dev.tech.spring_data_jpa.categoria.CategoriaRepository;
import dev.tech.spring_data_jpa.item.Item;
import dev.tech.spring_data_jpa.item.ItemRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class Tutorial05Test {

    public static final String CATEGORIA_NOME = "Equipamento eletrônico";
    public static final String ITEM_NOME = "Tocador de fitas VHS";

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Test
    @Transactional
    void salvarItemComCategoria() {
        Categoria categoria = new Categoria(CATEGORIA_NOME);
        categoriaRepository.save(categoria);

        Item item = new Item();
        item.setNome(ITEM_NOME);
        item.getCategorias().add(categoria);
        itemRepository.save(item);

        itemRepository.findById(item.getId())
                .ifPresent(itemDoRepositorio -> {
                    assertEquals(1, itemDoRepositorio.getCategorias().size());
                    var categoriaDoItem = itemDoRepositorio.getCategorias().stream().findFirst().orElseThrow();
                    assertEquals(new Categoria(CATEGORIA_NOME), categoriaDoItem);
                });
    }
}
