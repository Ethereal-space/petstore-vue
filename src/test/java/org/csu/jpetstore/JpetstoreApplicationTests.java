package org.csu.jpetstore;

import org.csu.jpetstore.domain.Item;
import org.csu.jpetstore.domain.Product;
import org.csu.jpetstore.service.CatalogService;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.List;

@SpringBootTest
@MapperScan("org.csu.jpetstore.persistence")
class JpetstoreApplicationTests {

    @Autowired
    private CatalogService catalogService;

    /*@Test
    void testCategory(){
        Product product=catalogService.getProduct("BIRDS");
    }*/
    @Test
    void testItem(){
        Item item=catalogService.getItem("EST-1");
        System.out.println(item);
    }
}
