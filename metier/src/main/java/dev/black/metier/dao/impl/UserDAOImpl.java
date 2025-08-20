package dev.black.metier.dao.impl;

import dev.black.metier.dao.UserDAO;
import dev.black.metier.entity.User;
import dev.black.metier.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class UserDAOImpl implements UserDAO {

    @Override
    public Optional<User> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(User.class, id));
        }
    }

    @Override
    public Optional<User> findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery("FROM User WHERE email = :email", User.class);
            query.setParameter("email", email);
            return query.uniqueResultOptional();
        }
    }

    @Override
    public List<User> findAll(int page, int size, String sort, String firstName, String lastName, String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("FROM User WHERE 1=1");
            if (firstName != null && !firstName.isEmpty()) hql.append(" AND firstName LIKE :firstName");
            if (lastName != null && !lastName.isEmpty()) hql.append(" AND lastName LIKE :lastName");
            if (email != null && !email.isEmpty()) hql.append(" AND email LIKE :email");
            if (sort != null && !sort.isEmpty()) hql.append(" ORDER BY ").append(sort);
            Query<User> query = session.createQuery(hql.toString(), User.class);
            if (firstName != null && !firstName.isEmpty()) query.setParameter("firstName", "%" + firstName + "%");
            if (lastName != null && !lastName.isEmpty()) query.setParameter("lastName", "%" + lastName + "%");
            if (email != null && !email.isEmpty()) query.setParameter("email", "%" + email + "%");
            query.setFirstResult(page * size);
            query.setMaxResults(size);
            return query.list();
        }
    }

    @Override
    public User save(User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(user);
            tx.commit();
            return user;
        }
    }

    @Override
    public User update(User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(user);
            tx.commit();
            return user;
        }
    }

    @Override
    public void delete(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            User user = session.get(User.class, id);
            if (user != null) session.delete(user);
            tx.commit();
        }
    }

    @Override
    public boolean existsByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class);
            query.setParameter("email", email);
            return query.uniqueResult() > 0;
        }
    }

    @Override
    public boolean existsById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(u) FROM User u WHERE u.id = :id", Long.class);
            query.setParameter("id", id);
            return query.uniqueResult() > 0;
        }
    }
}
