package com.example.jpa_test_board_csh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class JpaTestBoardCshApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaTestBoardCshApplication.class, args);
    }

}
