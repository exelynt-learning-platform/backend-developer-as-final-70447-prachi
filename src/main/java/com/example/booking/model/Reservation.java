package com.example.booking.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="reservations", uniqueConstraints=@UniqueConstraint(columnNames={"user_id","resource_id","start_date","end_date"}))
public class Reservation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
 @ManyToOne(optional=false) @JoinColumn(name="resource_id") private Resource resource;
 @NotNull @Column(name="start_date") private LocalDate startDate;
 @NotNull @Column(name="end_date") private LocalDate endDate;
 @NotNull @DecimalMin("0.00") @Column(precision=12,scale=2,nullable=false) private BigDecimal price;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private ReservationStatus status=ReservationStatus.PENDING;
 public Reservation() {}
 public Long getId()
 {
	 return id;
  }
 public void setId(Long id)
  {
	  this.id=id;
   }
 public User getUser()
 {
	 return user;
  } public void setUser(User user)
  {
	  this.user=user;
   }
 public Resource getResource()
 {
	 return resource;
  }
 public void setResource(Resource resource)
  {
	 this.resource=resource;
   }
 public LocalDate getStartDate()
 
 {
	 return startDate;
  }
    public void setStartDate(LocalDate d)
  {
    	this.startDate=d;
   }
 public LocalDate getEndDate()
 
 {
	 return endDate;
  } 
 public void setEndDate(LocalDate d)
 {
	 this.endDate=d;
  }
 public BigDecimal getPrice()
 {
	 return price;
  }
 public void setPrice(BigDecimal p)
  {
	 this.price=p;
   }
 public ReservationStatus getStatus()
 {
	 return status;
  }
 public void setStatus(ReservationStatus s)
  {
	 this.status=s;
  }
}
