package com.cibertecLPII_T1_Sosa_Julio_1.entity;


import javax.persistence.*;

@Entity
@Table(name="category")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_cat;

    @Column(nullable=false)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private FrecuenciaCompra frecuencia_compra;

	public int getId_cat() {
		return id_cat;
	}

	public void setId_cat(int id_cat) {
		this.id_cat = id_cat;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public FrecuenciaCompra getFrecuencia_compra() {
		return frecuencia_compra;
	}

	public void setFrecuencia_compra(FrecuenciaCompra frecuencia_compra) {
		this.frecuencia_compra = frecuencia_compra;
	}

   
}