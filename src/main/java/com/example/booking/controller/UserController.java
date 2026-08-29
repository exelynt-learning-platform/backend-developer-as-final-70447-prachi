package com.example.booking.controller;
import com.example.booking.model.User; 
import com.example.booking.service.UserService; 
import jakarta.validation.Valid; 
import org.springframework.web.bind.annotation.*; 
import java.util.*;
@RestController
@RequestMapping("/users") 
public class UserController 
{
 private final UserService s; 
 public UserController(UserService s)
 {
	 this.s=s;
 }
 @PostMapping 
 public User create(@Valid @RequestBody User u)
 {
	 return s.create(u);
 }
 @GetMapping public List<User> all()
 {
	 return s.all();
 } 
 @GetMapping("/{id}") 
 public User get(@PathVariable Long id)
 {
	 return s.get(id);
 }
}
