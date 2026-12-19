package com.betacom.objects;

import java.io.Serializable;

/*
 * questa classe sarà da serializzare, può essere convertito in una sequenza di byte
 * serve a: salvare un oggetto su file, mandarlo in rete, salvarlo in sessione (es. nelle web app)
 */
public class Address implements Serializable{

	//numero di versione dell'oggetto, perchè può avere più versioni in altri progetti
	private static final long serialVersionUID = 1L;

	private String street;
	private String city;
	private String name;
	private Boolean sesso;
	private String desc;
	//con transient, questo attributo non viene passato
	private transient String pwd;
	
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Boolean getSesso() {
		return sesso;
	}
	public void setSesso(Boolean sesso) {
		this.sesso = sesso;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	
	@Override
	public String toString() {
		return "Address [street=" + street + ", city=" + city + ", name=" + name + ", sesso=" + sesso + ", desc=" + desc
				+ ", pwd=" + pwd + "]";
	}
	
}
