package com.jfs.model;

import org.hibernate.annotations.GeneratorType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AmazonOrders {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	long orderId;
	
	String name;
	
	String Status;
	
	@PrePersist
	public void setStatus() {
		this.Status="Ordered";
	}
}
