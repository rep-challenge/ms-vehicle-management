package com.github.repchallenge.msvehiclemanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories
public class MsVehicleManagementApplication {
  public static void main(String[] args) {
    SpringApplication.run(MsVehicleManagementApplication.class, args);
  }
}
