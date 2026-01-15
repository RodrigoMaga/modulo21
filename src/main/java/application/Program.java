package application;

import entities.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Program {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        Person p = em.find(Person.class, 2);
        em.getTransaction().begin(); //sempre que for iniciar qualquer alteração no banco
        em.remove(p);
        em.getTransaction().commit(); //para aplicar as alterações

        System.out.println("Done!");
        em.close();
        emf.close();
    }
}
