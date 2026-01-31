package com.cibertecLPII_T1_Sosa_Julio_1.entity;

import javax.persistence.*;


@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_prod;

    @Column(nullable = false)
    private String nom_prod;

    @ManyToOne
    @JoinColumn(name = "id_cat")
    private Category category;

    private int stock_actual;

    // Getters y setters
    public int getId_prod() { return id_prod; }
    public void setId_prod(int id_prod) { this.id_prod = id_prod; }

    public String getNom_prod() { return nom_prod; }
    public void setNom_prod(String nom_prod) { this.nom_prod = nom_prod; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public int getStock_actual() { return stock_actual; }
    public void setStock_actual(int stock_actual) { this.stock_actual = stock_actual; }
}