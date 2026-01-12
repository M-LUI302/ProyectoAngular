package com.mx.ApiRestAngular.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ASUNTOS")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Asuntos {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID", columnDefinition = "NUMBER", nullable = false)
	private Integer id;
	
	@Column(name = "ITEM", columnDefinition = "VARCHAR2(100)", nullable = false)
	private String item;
	
	@Column(name = "PADRE", columnDefinition = "NUMBER", nullable = false)
	private Float padre;
	
	@Column(name = "ACCESO", columnDefinition = "NUMBER", nullable = false)
	private Float acceso;
	
	@Column(name = "RUTA", columnDefinition = "VARCHAR2(100)", nullable = false)
	private String ruta;
}
