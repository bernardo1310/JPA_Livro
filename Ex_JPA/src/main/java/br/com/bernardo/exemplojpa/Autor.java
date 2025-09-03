package br.com.bernardo.exemplojpa;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Autor {
	@Id @GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id, data_nasc;
	private String nome, pais;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getData_nasc() {
		return data_nasc;
	}
	public void setData_nasc(Integer data_nasc) {
		this.data_nasc = data_nasc;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getPais() {
		return pais;
	}
	public void setPais(String pais) {
		this.pais = pais;
	}
	
}
