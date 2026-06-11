package com.skillfactory.azienda.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="TitoliDipendenti")
public class TitoloDipendente {
	@Id 
	@GeneratedValue (strategy=GenerationType.IDENTITY)

	private long id;
	@Column (nullable=false, name="id_titolo_di_studio")
	private TitoloDiStudio idTitoloDiStudio;
	@ManyToOne
	@JoinColumn (name="titoli_di_studio")
	private Dipendente dipendente;
	@Column (length=250, nullable=false)
	private String descrizione;
	@Column (nullable=false, precision=5,scale=2)
	private BigDecimal voto;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public TitoloDiStudio getIdTitoloDiStudio() {
		return idTitoloDiStudio;
	}
	public void setIdTitoloDiStudio(TitoloDiStudio idTitoloDiStudio) {
		this.idTitoloDiStudio = idTitoloDiStudio;
	}
	public Dipendente getDipendente() {
		return dipendente;
	}
	public void setDipendente(Dipendente dipendente) {
		this.dipendente = dipendente;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	public BigDecimal getVoto() {
		return voto;
	}
	public void setVoto(BigDecimal voto) {
		this.voto = voto;
	}
	
	
	
}
