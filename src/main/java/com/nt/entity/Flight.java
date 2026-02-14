package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Table(name="FLIGHT_INFORMATION")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Flight {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer fId;
	
	@Column(length=30)
	@NonNull
	private String fName;
	
	@Column(length=30)
	@NonNull
	private String fNo;

	@Column(length=30)
	@NonNull
	private String airlineName;
	
	@Column
	@NonNull
	private Double ticketPrice;

	@Column
	@NonNull
	private Integer totalSeats;
}
