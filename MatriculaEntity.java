package com.atividade1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MatriculaEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String data;
	private int matricula;
	private String status;
	
	public MatriculaEntity() {
		
	}
	
	public MatriculaEntity(String data, int matricula, String status) {
		this.data = data;
		this.matricula = matricula;
		this.status = status;
	}

	public Long getId() {
		return id;
	}
	
	public String getData() {
		return data;
	}


	public int getMatricula() {
		return matricula;
	}

	public String getStatus() {
		return status;
	}


	

}
