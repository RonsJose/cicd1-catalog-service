package ie.atu.cicd1.catalog;

import ie.atu.cicd1.catalog.Model.Product;
import ie.atu.cicd1.catalog.Repository.CategoryRepository;
import ie.atu.cicd1.catalog.Repository.ProductRepository;
import ie.atu.cicd1.catalog.Service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @Mock
    CategoryRepository categoryRepository;
    @InjectMocks
    private ProductService productService;

    @Test
    void returnsProductsAboveMinimumPrice(){
        BigDecimal price = new BigDecimal("100");
        Product laptop = new Product();
        laptop.setName("laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        when(productRepository.findByMinimumPrice(price))
        .thenReturn(List.of(laptop));

        List<Product> result = productService.getByMinimumPrice(price);

        assertEquals(1,result.size());
        assertEquals("laptop",result.get(0).getName());
        verify(productRepository).findByMinimumPrice(price);
    }

    @Test
    void returnsEmptyListWhenNoProductsQualify(){
        BigDecimal price = new BigDecimal("5000");
        Product laptop = new Product();
        laptop.setName("laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        when(productRepository.findByMinimumPrice(price)).thenReturn(List.of());

        List<Product> result = productService.getByMinimumPrice(price);

        assertEquals(0,result.size());
        verify(productRepository).findByMinimumPrice(price);
    }
}
