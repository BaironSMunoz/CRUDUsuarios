/*Integrante: Bairon Scott Muñoz Sepúlveda
* Sección 1 Ingenieria de Software
* Profesor: Gastón Marquéz - Roberto Anabalon*/

package com.api.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*Indica al sping boot que esta en la clase principal, para que spring
configure y prepare la aplicación automaticamente cuando se ejecute*/
@SpringBootApplication
public class CrudApplication {
	public static void main(String[] args) {
		/*Inicia el Spring boot poniendo la aplicación en marcha para
		*realizar todas las operaciones que tiene*/
		SpringApplication.run(CrudApplication.class, args);
	}
}

