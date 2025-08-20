package dev.black.metier.dao.impl;

import dev.black.metier.dao.BookDAO;
import dev.black.metier.entity.Book;
import dev.black.metier.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class BookDAOImpl implements BookDAO {

    @Override
    public Optional<Book> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Book.class, id));
        }
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Book> query = session.createQuery("FROM Book WHERE isbn = :isbn", Book.class);
            query.setParameter("isbn", isbn);
            return query.uniqueResultOptional();
        }
    }

    @Override
    public List<Book> findAll(int page, int size, String sort, String title, String author, String genre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("FROM Book WHERE 1=1");
            if (title != null && !title.isEmpty()) hql.append(" AND title LIKE :title");
            if (author != null && !author.isEmpty()) hql.append(" AND author LIKE :author");
            if (genre != null && !genre.isEmpty()) hql.append(" AND genre LIKE :genre");
            if (sort != null && !sort.isEmpty()) hql.append(" ORDER BY ").append(sort);
            Query<Book> query = session.createQuery(hql.toString(), Book.class);
            if (title != null && !title.isEmpty()) query.setParameter("title", "%" + title + "%");
            if (author != null && !author.isEmpty()) query.setParameter("author", "%" + author + "%");
            if (genre != null && !genre.isEmpty()) query.setParameter("genre", "%" + genre + "%");
            query.setFirstResult(page * size);
            query.setMaxResults(size);
            return query.list();
        }
    }

    @Override
    public Book save(Book book) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(book);
            tx.commit();
            return book;
        }
    }

    @Override
    public Book update(Book book) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(book);
            tx.commit();
            return book;
        }
    }

    @Override
    public void delete(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Book book = session.get(Book.class, id);
            if (book != null) session.delete(book);
            tx.commit();
        }
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(b) FROM Book b WHERE b.isbn = :isbn", Long.class);
            query.setParameter("isbn", isbn);
            return query.uniqueResult() > 0;
        }
    }

    @Override
    public boolean isBookAvailable(String isbn) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(l) FROM Loan l WHERE l.book.isbn = :isbn AND l.status = 'ON_LOAN'", Long.class);
            query.setParameter("isbn", isbn);
            return query.uniqueResult() == 0;
        }
    }

    @Override
    public boolean existsById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(b) FROM Book b WHERE b.id = :id", Long.class);
            query.setParameter("id", id);
            return query.uniqueResult() > 0;
        }
    }
}
