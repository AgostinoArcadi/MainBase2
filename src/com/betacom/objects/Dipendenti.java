package com.betacom.objects;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
public class Dipendenti {
	
	private Integer idDipendente;
	private String nome;
	private String cognome;
	private LocalDate dataAssunzione;
	private String telefono;
	private String mansione;
	private Double stipendio;
	private Integer idUfficio;

}
