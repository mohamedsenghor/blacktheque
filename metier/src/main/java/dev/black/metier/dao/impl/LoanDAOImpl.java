package dev.black.metier.dao.impl;

import dev.black.metier.dao.LoanDAO;
import dev.black.metier.entity.Loan;
import dev.black.metier.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class LoanDAOImpl implements LoanDAO {

    @Override
    public Optional<Loan> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Loan.class, id));
        }
    }

    @Override
    public List<Loan> findAll(int page, int size, String sort, Long bookId, Long userId, String status, LocalDate loanDateFrom, LocalDate loanDateTo, LocalDate dueDateFrom, LocalDate dueDateTo) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("FROM Loan WHERE 1=1");
            if (bookId != null) hql.append(" AND book.id = :bookId");
            if (userId != null) hql.append(" AND user.id = :userId");
            if (status != null && !status.isEmpty()) hql.append(" AND status = :status");
            // Loan date filtering
            if (loanDateFrom != null && loanDateTo != null) {
                hql.append(" AND loanDate >= :loanDateFrom AND loanDate <= :loanDateTo");
            } else if (loanDateFrom != null) {
                hql.append(" AND loanDate >= :loanDateFrom");
            } else if (loanDateTo != null) {
                hql.append(" AND loanDate <= :loanDateTo");
            }
            // Due date filtering
            if (dueDateFrom != null && dueDateTo != null) {
                hql.append(" AND dueDate >= :dueDateFrom AND dueDate <= :dueDateTo");
            } else if (dueDateFrom != null) {
                hql.append(" AND dueDate >= :dueDateFrom");
            } else if (dueDateTo != null) {
                hql.append(" AND dueDate <= :dueDateTo");
            }
            if (sort != null && !sort.isEmpty()) hql.append(" ORDER BY ").append(sort);
            Query<Loan> query = session.createQuery(hql.toString(), Loan.class);
            if (bookId != null) query.setParameter("bookId", bookId);
            if (userId != null) query.setParameter("userId", userId);
            if (status != null && !status.isEmpty()) query.setParameter("status", status);
            // Set loan date parameters
            if (loanDateFrom != null) query.setParameter("loanDateFrom", loanDateFrom);
            if (loanDateTo != null) query.setParameter("loanDateTo", loanDateTo);
            // Set due date parameters
            if (dueDateFrom != null) query.setParameter("dueDateFrom", dueDateFrom);
            if (dueDateTo != null) query.setParameter("dueDateTo", dueDateTo);
            query.setFirstResult(page * size);
            query.setMaxResults(size);
            return query.list();
        }
    }

    @Override
    public Loan save(Loan loan) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(loan);
            tx.commit();
            return loan;
        }
    }

    @Override
    public Loan update(Loan loan) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(loan);
            tx.commit();
            return loan;
        }
    }

    @Override
    public void delete(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Loan loan = session.get(Loan.class, id);
            if (loan != null) session.delete(loan);
            tx.commit();
        }
    }

    @Override
    public boolean existsActiveLoanForBook(Long bookId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(l) FROM Loan l WHERE l.book.id = :bookId AND l.status = 'ON_LOAN'", Long.class);
            query.setParameter("bookId", bookId);
            return query.uniqueResult() > 0;
        }
    }

    @Override
    public boolean existsActiveLoanForUser(Long userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(l) FROM Loan l WHERE l.user.id = :userId AND l.status = 'ON_LOAN'", Long.class);
            query.setParameter("userId", userId);
            return query.uniqueResult() > 0;
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    public boolean existsById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(l) FROM Loan l WHERE l.id = :id", Long.class);
            query.setParameter("id", id);
            return query.uniqueResult() > 0;
        }
    }
}
