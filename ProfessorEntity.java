package com.atividade1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProfessorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private String email;
	private String especialidade;
	
	public ProfessorEntity() {
		
	}
	
	public ProfessorEntity(String nome, String email, String especialidade) {
		this.nome = nome;
		this.email = email;
		this.especialidade = especialidade;
	}
	
	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}


	public String getEmail() {
		return email;
	}


	public String getEspecialidade() {
		return especialidade;
	}

	
	

}
