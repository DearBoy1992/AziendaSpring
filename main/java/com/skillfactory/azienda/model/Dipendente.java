package com.skillfactory.azienda.model;

import java.math.BigDecimal;
import java.sql.Date;

import jakarta.persistence.*;

@Entity
@Table(name="dipendenti")
public class Dipendente {
	
	@Id 
	@GeneratedValue (strategy=GenerationType.IDENTITY)
	private long id;
	@Column (length=30,nullable=false)
	private String nome;
	@Column (length=30,nullable=false)
	private String cognome;
	@Column (length=30,nullable=false, name="luogo_di_nascita")
	private String luogoNascita;
	@Column (nullable=false , name="data_di_nascita")
	private Date dataNascita;
	@Column (length=30,nullable=false)
	private String sesso;
	@Column (length=30,nullable=false,unique=true , name="codice_fiscale")
	private String codiceFiscale;
	@Column (nullable=false, precision=10,scale=2)
	private BigDecimal stipendio;
	@ManyToOne
	@JoinColumn (name="Id_ruolo")
	private Ruolo ruolo;
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	public String getLuogoNascita() {
		return luogoNascita;
	}
	public void setLuogoNascita(String luogoNascita) {
		this.luogoNascita = luogoNascita;
	}
	public Date getDataNascita() {
		return dataNascita;
	}
	public void setDataNascita(Date dataNascita) {
		this.dataNascita = dataNascita;
	}
	public String getSesso() {
		return sesso;
	}
	public void setSesso(String sesso) {
		this.sesso = sesso;
	}
	public String getCodiceFiscale() {
		return codiceFiscale;
	}
	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}
	public BigDecimal getStipendio() {
		return stipendio;
	}
	public void setStipendio(BigDecimal stipendio) {
		this.stipendio = stipendio;
	}
	public Ruolo getRuolo() {
		return ruolo;
	}
	public void setRuolo(Ruolo ruolo) {
		this.ruolo = ruolo;
	}
	


	
}
