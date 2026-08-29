package com.example.booking.service;
import com.example.booking.model.User; import com.example.booking.repository.UserRepository; import com.example.booking.exception.*;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class UserService {
 private final UserRepository repo; public UserService(UserRepository r)
 
 {
	 repo=r;
 }
 public User create(User u)
 {
	 return repo.save(u);
 }
 public List<User> all()
 {
	 return repo.findAll();
 }
 public User get(Long id)
 {
  Optional<User> found=repo.findById(id);
  if(found.isEmpty()) throw new NotFoundException("User not found: "+id);
  return found.get();
 }
}
