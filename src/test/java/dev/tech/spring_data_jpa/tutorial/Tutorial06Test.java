package dev.tech.spring_data_jpa.tutorial;

import dev.tech.spring_data_jpa.item.Item;
import dev.tech.spring_data_jpa.item.ItemRepository;
import dev.tech.spring_data_jpa.item.QrCode;
import dev.tech.spring_data_jpa.item.QrCodeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class Tutorial06Test {

    @Autowired
    private QrCodeRepository qrCodeRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Test
    void cascadeTypePersist() {
        QrCode qrCode = new QrCode();
        qrCode.setCodigo("QRCODE PERSIST");
//        qrCodeRepository.save(qrCode); // como já tem o PERSIST no Item, não precisa salvar o QRCode antes no repositório

        Item item = new Item();
        item.setNome("ITEM PERSIST");
        item.setQrCode(qrCode);
        itemRepository.save(item);

        var itemDoRepositorio = itemRepository.findById(item.getId()).orElseThrow();
        assertNotNull(itemDoRepositorio.getQrCode());
        assertEquals("QRCODE PERSIST", itemDoRepositorio.getQrCode().getCodigo());
    }

    @Test
    void cascadeTypeMerge() {
        var qrCode = new QrCode();
        qrCode.setCodigo("QrCode MERGE 1");

        var item = new Item();
        item.setNome("Item MERGE 1");
        item.setQrCode(qrCode);
        itemRepository.save(item);

        item.setNome("Item MERGE 2");
        qrCode.setCodigo("QrCode MERGE 2");
        itemRepository.save(item);

        var itemDoRepositorio = itemRepository.findById(item.getId()).orElseThrow();
        assertEquals("Item MERGE 2", itemDoRepositorio.getNome());
        assertNotNull(itemDoRepositorio.getQrCode());
        assertEquals("QrCode MERGE 2", itemDoRepositorio.getQrCode().getCodigo());
    }

    @Test
    void cascadeTypeRemove() {
        var qrCode = new QrCode();
        qrCode.setCodigo("QrCode REMOVE 1");

        var item = new Item();
        item.setNome("Item REMOVE 1");
        item.setQrCode(qrCode);
        itemRepository.save(item);

        itemRepository.delete(item);

        assertTrue(itemRepository.findById(item.getId()).isEmpty());
        assertTrue(qrCodeRepository.findById(qrCode.getId()).isEmpty());
    }
}
