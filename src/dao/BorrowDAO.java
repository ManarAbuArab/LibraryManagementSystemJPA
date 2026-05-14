package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import models.Book;
import models.Borrow;
import models.Student;

public class BorrowDAO {

    public List<Borrow> findAll() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT b FROM Borrow b ORDER BY b.borrowId",
                    Borrow.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public boolean insertOne(Borrow borrow) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            Student managedStudent = em.find(Student.class, borrow.getStudentId());
            Book managedBook = em.find(Book.class, borrow.getBookId());

            borrow.setStudent(managedStudent);
            borrow.setBook(managedBook);

            transaction.begin();
            em.persist(borrow);
            transaction.commit();

            return true;

        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }

            ex.printStackTrace();
            return false;

        } finally {
            em.close();
        }
    }

    public boolean updateOne(Borrow borrow) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            Borrow managedBorrow = em.find(Borrow.class, borrow.getBorrowId());

            if (managedBorrow == null) {
                transaction.rollback();
                return false;
            }

            managedBorrow.setReturnDateValue(borrow.getReturnDateValue());
            managedBorrow.setStatus(borrow.getStatus());

            em.merge(managedBorrow);
            transaction.commit();

            return true;

        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }

            ex.printStackTrace();
            return false;

        } finally {
            em.close();
        }
    }

    public boolean deleteOne(Borrow borrow) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            Borrow managedBorrow = em.find(Borrow.class, borrow.getBorrowId());

            if (managedBorrow == null) {
                transaction.rollback();
                return false;
            }

            em.remove(managedBorrow);
            transaction.commit();

            return true;

        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }

            ex.printStackTrace();
            return false;

        } finally {
            em.close();
        }
    }

    public List<Borrow> findBorrowedBooks() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT b FROM Borrow b WHERE b.status = false ORDER BY b.borrowId",
                    Borrow.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public List<Borrow> searchByBookAndStudentId(int bookId, int studentId) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT b FROM Borrow b "
                    + "WHERE b.book.bookId = :bookId "
                    + "AND b.student.studentId = :studentId "
                    + "ORDER BY b.borrowId",
                    Borrow.class
            )
                    .setParameter("bookId", bookId)
                    .setParameter("studentId", studentId)
                    .getResultList();

        } finally {
            em.close();
        }
    }
}