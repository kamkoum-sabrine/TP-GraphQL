package com.example.BookDetails;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookDetailsApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookDetailsApplication.class, args);
		System.out.println("Application GraphQL démarrée sur http://localhost:8081");
		System.out.println("GraphiQL disponible sur http://localhost:8081/graphiql");
	}

}
