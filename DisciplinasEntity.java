package com.atividade1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DisciplinasEntity {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private int cargaHoraria;
	private String descricao;
	
	public DisciplinasEntity(String nome, int cargaHoraria, String descricao) {
		this.nome = nome;
		this.cargaHoraria = cargaHoraria;
		this.descricao = descricao;
	}
	
	public DisciplinasEntity() {
		
	}

	public Long getId() {
		return id;
	}
	
	public String getNome() {
		return nome;
	}


	public int getCargaHoraria() {
		return cargaHoraria;
	}


	public String getDescricao() {
		return descricao;
	
	
	
	}

}
