package com.example.booking.controller;
import com.example.booking.model.*; 
import com.example.booking.dto.*; 
import com.example.booking.service.ReservationService; 
import jakarta.validation.Valid; 
import org.springframework.web.bind.annotation.*; 
import org.springframework.data.domain.*; 
import java.math.BigDecimal;
@RestController 
@RequestMapping("/reservations") 
public class ReservationController {
 private final ReservationService s; 
 public ReservationController(ReservationService s)
 {
	 this.s=s;
 }
 @PostMapping 
 public Reservation create(@Valid @RequestBody ReservationRequest q)
 {
	 return s.create(q);
 }
 @GetMapping("/{id}") 
 public Reservation get(@PathVariable Long id)
 {
	 return s.get(id);
 }
 @GetMapping 
 public Page<Reservation> search(@RequestParam(required=false)Long userId,
		 @RequestParam(required=false)ReservationStatus status,
		 @RequestParam(required=false)BigDecimal minPrice,
		 @RequestParam(required=false)BigDecimal maxPrice,
		 @RequestParam(defaultValue="0")int page,
		 @RequestParam(defaultValue="10")int size,
		 @RequestParam(defaultValue="id")String sort,
		 @RequestParam(defaultValue="asc")String dir)
 {
	 return s.search(userId,status,minPrice,maxPrice,page,size,sort,dir);
 }
 @PutMapping("/{id}/status") 
 public Reservation status(@PathVariable Long id,@RequestParam ReservationStatus status)
 { 
	 return s.update(id,status);
 }
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id)
 {
	 s.delete(id);
 }
}
