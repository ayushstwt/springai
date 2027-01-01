package com.ayshriv.springai;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// The context needs Qdrant, and Docker Compose support is skipped in tests by default
@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")
class SpringaiApplicationTests {

	@Test
	void contextLoads() {
	}

}
