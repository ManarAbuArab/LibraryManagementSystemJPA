package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Book;

public class BookDAO {

    public List<Integer> getAllbooksids() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT b.bookId FROM Book b ORDER BY b.bookId",
                    Integer.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public Book findById(int bookId) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(Book.class, bookId);
        } finally {
            em.close();
        }
    }
}