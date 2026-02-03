package dev.rivasjf.food.server;

import dev.rivasjf.food.server.Product.entity.Product;
import dev.rivasjf.food.server.Product.repository.ProductRepository;
import dev.rivasjf.food.server.SaleSession.entity.SaleSession;
import dev.rivasjf.food.server.SaleSession.repository.SaleSessionRepository;
import dev.rivasjf.food.server.Sales.dto.SaleCreateDto;
import dev.rivasjf.food.server.Sales.dto.SaleProductCreateDto;
import dev.rivasjf.food.server.Sales.dto.SaleResponseDto;
import dev.rivasjf.food.server.Sales.service.ISaleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class FoodServerApplicationTests {

	@Autowired
	private ISaleService saleService;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private SaleSessionRepository saleSessionRepository;

	@BeforeEach
	void setUp() {
		// Create a product
		Product product = Product.builder()
				.name("Test Product")
				.price(new BigDecimal("100.00"))
				.active(true)
				.build();
		productRepository.save(product);

		// Create an active session
		SaleSession session = SaleSession.builder()
				.date(LocalDate.now())
				.openedAt(LocalDateTime.now())
				.active(true)
				.build();
		saleSessionRepository.save(session);
	}

	@Test
	void contextLoads() {
	}

	@Test
	void createSale_ShouldSucceed() {
		Product product = productRepository.findAll().get(0);
		SaleProductCreateDto productDto = SaleProductCreateDto.builder()
				.id(product.getId())
				.quantity(2)
				.build();

		SaleCreateDto saleCreateDto = SaleCreateDto.builder()
				.products(List.of(productDto))
				.discount(BigDecimal.ZERO)
				.build();

		SaleResponseDto response = saleService.createSale(saleCreateDto);

		assertNotNull(response);
		assertNotNull(response.id());
		assertEquals(1, response.products().size());
		assertEquals(new BigDecimal("200.00"), response.total());
	}
}
