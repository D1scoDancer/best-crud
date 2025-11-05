package ru.d1scodancer.best_crud;

import org.springframework.boot.SpringApplication;

public class TestBestCrudApplication {

    public static void main(String[] args) {
        SpringApplication.from(BestCrudApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
