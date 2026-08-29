package com.example.booking.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="resources")
public class Resource {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name;
 private String description;
 private boolean available=true;
 public Resource() {}
 public Long getId()
 {
	 return id;
 }
 public void setId(Long id)
 {
	 this.id=id;
 }
 public String getName()
 {
	 return name;
  }
 public void setName(String name)
  {
	 this.name=name;
  }
 public String getDescription()
 
 {
	 return description;
  }
 public void setDescription(String description)
  {
	 this.description=description;
   }
 public boolean isAvailable()
 {
	 return available;
 } 
 public void setAvailable(boolean available)
 {
	 this.available=available;
  }
}
