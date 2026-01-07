package com.example.config;

import com.example.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ProjectConfig {

    @Bean
    Vehicle vehicle1() {
        var veh = new Vehicle();
        veh.setName("Audi");
        return veh;
    };

    //providing custom name to bean
    @Bean(value="toyotaVehicle")
    Vehicle vehicle2() {
        var veh = new Vehicle();
        veh.setName("Toyota");
        return veh;
    };

    //primary bean is the one which spring will choose if it has multiple options
    @Primary
    @Bean("lexusVehicle")
    Vehicle vehicle3() {
        var veh = new Vehicle();
        veh.setName("Lexus");
        return veh;
    };

    @Bean
    String hello() {
        return "hello";
    };

    @Bean
    Integer number() {
        return 1;
    }


}
