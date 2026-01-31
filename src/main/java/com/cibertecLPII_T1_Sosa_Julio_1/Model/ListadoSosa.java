package com.cibertecLPII_T1_Sosa_Julio_1.Model;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.cibertecLPII_T1_Sosa_Julio_1.entity.Inventory;

import java.util.List;

public class ListadoSosa {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BD1_Sosa_Julio");
        EntityManager em = emf.createEntityManager();

        List<Inventory> lista =
        	    em.createQuery("SELECT i FROM Inventory i", Inventory.class)
        	      .getResultList();

        for (Inventory i : lista) {
            System.out.println(
                "Número de Inventario: " + i.getId_inv() +
                " | Fecha: " + i.getFecha() +
                " | Nombre del Producto: " + i.getProduct().getNom_prod() +
                " | Número de Categoría: " + i.getProduct().getCategory().getId_cat() +
                " | Costo de Ingreso: " + i.getCosto_ingreso()
            );
        }


        em.close();
        emf.close();
        
    }
}