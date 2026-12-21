package com.quadstacksolutions.lebastardo_food;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(TestcontainersConfiguration.class)
@ActiveProfiles("test")
@SpringBootTest
class LebastardoFoodApplicationTests {

	@Autowired
	private WebApplicationContext context;

	@Test
	void publicImageEndpointIsAccessibleAndOtherRoutesRequireAuthentication() throws Exception {
		var mvc = MockMvcBuilders.webAppContextSetup(context).apply(springSecurity()).build();
		mvc.perform(get("/api/v1/images/url").param("path", "Platos/image.jpg"))
				.andExpect(status().isOk());
		mvc.perform(get("/api/v1/other")).andExpect(status().isUnauthorized());
	}

}
