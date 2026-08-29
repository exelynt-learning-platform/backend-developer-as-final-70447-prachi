package com.example.booking.service;
import com.example.booking.model.Resource; import com.example.booking.repository.ResourceRepository; import com.example.booking.exception.*;
import org.springframework.stereotype.Service; import org.springframework.data.domain.*; import java.util.*;
@Service public class ResourceService
{
 private final ResourceRepository repo; 
 public ResourceService(ResourceRepository r)
 {
	 repo=r;
 }
 public Resource create(Resource r)
 
 {
	 return repo.save(r);
  }
 public Resource get(Long id)
 
 {
	 Optional<Resource> found=repo.findById(id); 
	 if(found.isEmpty()) throw new NotFoundException("Resource not found: "+id);
	 return found.get();
  }
 public Page<Resource> all(int page,int size,String sort,String dir)
 {
	 Sort s=Sort.by(Sort.Direction.fromString(dir),sort);
	 return repo.findAll(PageRequest.of(Math.max(page,0),Math.max(size,1),s));
  }
 public Resource update(Long id,Resource x)
 
 {
	 Resource r=get(id);r.setName(x.getName());r.setDescription(x.getDescription());r.setAvailable(x.isAvailable());
	 return repo.save(r);
  }
 public void delete(Long id)
 
 {
	 if(!repo.existsById(id))throw new NotFoundException("Resource not found: "+id);repo.deleteById(id);
  }
}
