package com.example.booking.service;
import com.example.booking.model.*; import com.example.booking.dto.*; import com.example.booking.repository.*; import com.example.booking.exception.*;
import org.springframework.stereotype.Service; import org.springframework.data.domain.*; import org.springframework.data.jpa.domain.Specification; import jakarta.transaction.Transactional; import java.math.BigDecimal;
@Service public class ReservationService {
 private final ReservationRepository rr; private final UserRepository ur; private final ResourceRepository resr;
 public ReservationService(ReservationRepository rr,UserRepository ur,ResourceRepository resr)
 
 {
	 this.rr=rr;this.ur=ur;this.resr=resr;
 }
 @Transactional public Reservation create(ReservationRequest q)
 
 {
  if(q.getEndDate().isBefore(q.getStartDate())) throw new BadRequestException("endDate cannot be before startDate");
  java.util.Optional<User> uf=ur.findById(q.getUserId()); 
  if(uf.isEmpty()) throw new NotFoundException("User not found");
  java.util.Optional<Resource> rf=resr.findById(q.getResourceId());
  if(rf.isEmpty()) throw new NotFoundException("Resource not found");
  User u=uf.get(); Resource r=rf.get(); if(!r.isAvailable()) throw new BadRequestException("Resource is not available");
  Reservation x=new Reservation();
  x.setUser(u);
  x.setResource(r);
  x.setStartDate(q.getStartDate());
  x.setEndDate(q.getEndDate()); 
  x.setPrice(q.getPrice());
  x.setStatus(ReservationStatus.PENDING); 
  return rr.save(x);
 }
 public Reservation get(Long id)
 {
	 java.util.Optional<Reservation> f=rr.findById(id);
	 if(f.isEmpty()) throw new NotFoundException("Reservation not found: "+id); 
	 return f.get();
  }
 public Page<Reservation> search(Long userId,ReservationStatus status,BigDecimal min,BigDecimal max,int page,int size,String sort,String dir)
 {
  Specification<Reservation> s=null;
  if(userId!=null) s=and(s, new Specification<Reservation>()
  
  {
	  public jakarta.persistence.criteria.Predicate toPredicate(jakarta.persistence.criteria.Root<Reservation> root, jakarta.persistence.criteria.CriteriaQuery<?> query, jakarta.persistence.criteria.CriteriaBuilder cb)
	  
	    {
		  return cb.equal(root.get("user").get("id"),userId); 
		}
	  });
  if(status!=null) s=and(s, new Specification<Reservation>()
  {
	  public jakarta.persistence.criteria.Predicate toPredicate(jakarta.persistence.criteria.Root<Reservation> root, jakarta.persistence.criteria.CriteriaQuery<?> query, jakarta.persistence.criteria.CriteriaBuilder cb)
	  {
		  return cb.equal(root.get("status"),status);
	   }
	  });
  if(min!=null) s=and(s, new Specification<Reservation>()
  
  {
	  public jakarta.persistence.criteria.Predicate toPredicate(jakarta.persistence.criteria.Root<Reservation> root, jakarta.persistence.criteria.CriteriaQuery<?> query, jakarta.persistence.criteria.CriteriaBuilder cb)
	  {
		  return cb.greaterThanOrEqualTo(root.get("price"),min);
	   }
	  });
  if(max!=null) s=and(s, new Specification<Reservation>()
  
  {
	  public jakarta.persistence.criteria.Predicate toPredicate(jakarta.persistence.criteria.Root<Reservation> root, jakarta.persistence.criteria.CriteriaQuery<?> query, jakarta.persistence.criteria.CriteriaBuilder cb)
	  
	  {
		  return cb.lessThanOrEqualTo(root.get("price"),max); 
		}
	  });
  return rr.findAll(s,PageRequest.of(Math.max(page,0),Math.max(size,1),Sort.by(Sort.Direction.fromString(dir),sort)));
 }
 private Specification<Reservation> and(Specification<Reservation> a, Specification<Reservation> b)
 
 {
	 if(a==null) return b; return a.and(b); 
	 
}

  public Reservation update(Long id,ReservationStatus status){Reservation r=get(id);r.setStatus(status);return rr.save(r);
 }
 public void delete(Long id){if(!rr.existsById(id))throw new NotFoundException("Reservation not found");rr.deleteById(id);
 }
}
