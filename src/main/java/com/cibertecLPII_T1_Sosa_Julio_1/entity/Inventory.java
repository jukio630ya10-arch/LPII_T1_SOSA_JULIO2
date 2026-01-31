package com.cibertecLPII_T1_Sosa_Julio_1.entity;

import java.time.LocalDate;

import javax.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_inv;

    @Column(nullable = false)
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "id_prod")
    private Product product;

    private double costo_ingreso;

    @Column(nullable = false)
    private String motivo_ingreso;

    private int estado;

    // Getters y setters
    public int getId_inv() { return id_inv; }
    public void setId_inv(int id_inv) { this.id_inv = id_inv; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public double getCosto_ingreso() { return costo_ingreso; }
    public void setCosto_ingreso(double costo_ingreso) { this.costo_ingreso = costo_ingreso; }

    public String getMotivo_ingreso() { return motivo_ingreso; }
    public void setMotivo_ingreso(String motivo_ingreso) { this.motivo_ingreso = motivo_ingreso; }

    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }
}