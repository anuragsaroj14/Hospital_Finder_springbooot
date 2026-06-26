package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nit.controller.HospitalController;


@SpringBootApplication
public class Bootpro03MiniProjectHospitalFinderApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(
                        Bootpro03MiniProjectHospitalFinderApplication.class,
                        args);

        HospitalController controller =
                context.getBean(
                        HospitalController.class);

        controller.displayHospitals();
    }
}