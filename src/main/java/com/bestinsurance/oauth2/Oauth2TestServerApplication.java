package com.bestinsurance.oauth2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration;

@SpringBootApplication(exclude = {
    DataSourceAutoConfiguration.class,
    LiquibaseAutoConfiguration.class
})
public class Oauth2TestServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(Oauth2TestServerApplication.class, args);
	}

}
