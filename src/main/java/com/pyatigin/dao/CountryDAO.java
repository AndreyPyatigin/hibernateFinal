package com.pyatigin.dao;

import com.pyatigin.domain.Country;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class CountryDAO {
    private final SessionFactory sessionFactory;
    public CountryDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    public List<Country> getAllCountries() {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        List<Country> countries = session.createQuery("from Country").list();
        transaction.commit();
        return countries;
    }
}
