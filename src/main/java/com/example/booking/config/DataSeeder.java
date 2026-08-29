package com.example.booking.config;
import com.example.booking.model.*; import com.example.booking.repository.*; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
@Configuration public class DataSeeder {
 @Bean CommandLineRunner seed(UserRepository users, ResourceRepository resources){
  return new CommandLineRunner(){ public void run(String... args){
   if(users.count()==0){ users.save(new User("Admin","admin@example.com",Role.ADMIN)); users.save(new User("User","user@example.com",Role.USER)); }
   if(resources.count()==0){ Resource r=new Resource(); r.setName("Meeting Room A"); r.setDescription("Conference room"); r.setAvailable(true); resources.save(r); Resource x=new Resource(); x.setName("Projector"); x.setDescription("HD projector"); x.setAvailable(true); resources.save(x); }
  }};
 }
}
