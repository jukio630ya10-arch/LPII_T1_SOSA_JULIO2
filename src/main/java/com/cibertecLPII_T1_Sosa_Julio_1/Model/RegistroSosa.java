package com.cibertecLPII_T1_Sosa_Julio_1.Model;

import java.time.LocalDate;
import javax.persistence.*;

import com.cibertecLPII_T1_Sosa_Julio_1.entity.Inventory;
import com.cibertecLPII_T1_Sosa_Julio_1.entity.Product;

public class RegistroSosa {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("BD1_Sosa_Julio");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Product p = em.find(Product.class, 1);

        Inventory inv = new Inventory();
        inv.setFecha(LocalDate.now());
        inv.setProduct(p);
        inv.setCosto_ingreso(200.0);
        inv.setMotivo_ingreso("Prueba tres");
        inv.setEstado(1);

        em.persist(inv);
        em.getTransaction().commit();

        em.close();
        emf.close();

        System.out.println("Inventario insertado correctamente");
    }
}
