package com.skillfactory.azienda.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="TitoloDiStudio")
public class TitoloDiStudio {

	@Id 
	@GeneratedValue (strategy=GenerationType.IDENTITY)
	private long id;
	@Column (length=30,nullable=false, name="titolo_di_studio")
	private String titolo_di_studio;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTitolo_di_studio() {
		return titolo_di_studio;
	}
	public void setTitolo_di_studio(String titolo_di_studio) {
		this.titolo_di_studio = titolo_di_studio;
	}

}
