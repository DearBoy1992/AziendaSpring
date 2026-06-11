package com.skillfactory.azienda.model;

import jakarta.persistence.*;

@Entity
@Table(name="ruoli")
public class Ruolo {

	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column (length=30,nullable=false, name="nome_ruolo")
	private String ruolo;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getRuolo() {
		return ruolo;
	}
	public void setRuolo(String ruolo) {
		this.ruolo = ruolo;
	}
}