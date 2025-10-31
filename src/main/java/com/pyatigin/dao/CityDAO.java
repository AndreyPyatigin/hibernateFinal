package com.pyatigin.dao;

import com.pyatigin.domain.City;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class CityDAO {
    private final SessionFactory sessionFactory;
    public CityDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    public List<City> getCities(int offset, int limit) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Query<City> query = session.createQuery("from City", City.class);
        query.setFirstResult(offset);
        query.setMaxResults(limit);
        List<City> cities = query.list();
        session.getTransaction().commit();
        return cities;
    }
    public int getTotalCities() {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Query<Long> query = session.createQuery("select count(*) from City", Long.class);
        int intExact = Math.toIntExact(query.uniqueResult());
        session.getTransaction().commit();
        return intExact;
    }
}
