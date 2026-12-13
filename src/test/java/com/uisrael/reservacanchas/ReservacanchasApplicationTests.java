package com.uisrael.reservacanchas;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.ClienteEntity;

@SpringBootTest
class ReservacanchasApplicationTests {

	@Test
	void contextLoads() {
		ClienteEntity nuevo = new ClienteEntity();
		nuevo.setNombres("Mafer");
	}

}
