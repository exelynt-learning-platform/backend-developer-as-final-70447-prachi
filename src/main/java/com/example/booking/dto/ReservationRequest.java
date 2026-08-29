package com.example.booking.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public class ReservationRequest {
 @NotNull private Long userId;
 @NotNull private Long resourceId;
 @NotNull private LocalDate startDate;
 @NotNull private LocalDate endDate;
 @NotNull @DecimalMin("0.00")
 private BigDecimal price;
 public Long getUserId()
 {
	 return userId;
 } 
 public void setUserId(Long v)
 {
	 userId=v;
 }
 public Long getResourceId()
 {
	 return resourceId;
 } 
 public void setResourceId(Long v)
 {
	 resourceId=v;
 }
 public LocalDate getStartDate()
 {
	 return startDate;
 } 
 public void setStartDate(LocalDate v)
 {
	 startDate=v;
 }
 public LocalDate getEndDate()
 {
	 return endDate;
 } 
 public void setEndDate(LocalDate v)
 {
	 endDate=v;
 }
 public BigDecimal getPrice()
 {
	 return price;
 } 
 public void setPrice(BigDecimal v)
 {
	 price=v;
 }
}
