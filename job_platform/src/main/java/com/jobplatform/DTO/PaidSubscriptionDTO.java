
package com.jobplatform.DTO;

import java.time.LocalDate;

import com.jobplatform.Enum.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaidSubscriptionDTO {
	public Long id;

	public Double amount;
	public String userEmail;
	public LocalDate startDate;
	public LocalDate endDate;
	
	public PaymentStatus paymentStatus;
	public String invoiceUrl;
    
}
