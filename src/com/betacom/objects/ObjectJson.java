package com.betacom.objects;

public class ObjectJson {
	private String nome;
	private String cognome;
	private Boolean sesso;
	
	public ObjectJson() {}

	public ObjectJson(String nome, String cognome, Boolean sesso) {
		this.nome = nome;
		this.cognome = cognome;
		this.sesso = sesso;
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

	public Boolean getSesso() {
		return sesso;
	}

	public void setSesso(Boolean sesso) {
		this.sesso = sesso;
	}

	@Override
	public String toString() {
		return "ObjectJson [nome=" + nome + ", cognome=" + cognome + ", sesso=" + sesso + "]";
	}
	
}
