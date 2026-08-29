package com.example.booking.repository;
import com.example.booking.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.domain.*;
public interface ReservationRepository extends JpaRepository<Reservation,Long>, org.springframework.data.jpa.repository.JpaSpecificationExecutor<Reservation>
{
	
   Page<Reservation> findByUserId(Long userId, Pageable pageable);
   
}
