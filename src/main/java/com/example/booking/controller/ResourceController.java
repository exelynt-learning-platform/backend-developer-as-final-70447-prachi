package com.example.booking.controller;
import com.example.booking.model.Resource; 
import com.example.booking.service.ResourceService; 
import jakarta.validation.Valid; 
import org.springframework.web.bind.annotation.*; 
import org.springframework.data.domain.*;
@RestController 
@RequestMapping("/resources") 
public class ResourceController 
{
 private final ResourceService s; 
 public ResourceController(ResourceService s)
 {
	 this.s=s;
 }
 @GetMapping 
 public Page<Resource> all(@RequestParam(defaultValue="0")
 int page,@RequestParam(defaultValue="10")
 int size,@RequestParam(defaultValue="id")
 String sort,@RequestParam(defaultValue="asc")
 String dir)
 {
	 return s.all(page,size,sort,dir);
 }
 @GetMapping("/{id}") 
 public Resource get(@PathVariable Long id)
 {
	 return s.get(id);
 }
 @PostMapping 
 public Resource create(@Valid @RequestBody Resource r)
 {
	 return s.create(r);
 }
 @PutMapping("/{id}") 
 public Resource update(@PathVariable Long id,@Valid @RequestBody Resource r)
 {
	 return s.update(id,r);
 }
 @DeleteMapping("/{id}") 
 public void delete(@PathVariable Long id)
 {
	 s.delete(id);
 }
}
