package com.atividade1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AlunoEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private String email;
	private String dataNascimento;
	
	public AlunoEntity() {
		
	}
	
	public AlunoEntity(String nome, String email, String dataNascimento) {
		this.nome = nome;
		this.email = email;
		this.dataNascimento = dataNascimento;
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

	
	public String getDataNascimento() {
		return dataNascimento;
	}

	
}

