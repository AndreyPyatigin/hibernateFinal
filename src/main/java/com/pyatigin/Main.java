package com.pyatigin;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pyatigin.dao.CityDAO;
import com.pyatigin.dao.CountryDAO;
import com.pyatigin.domain.City;
import com.pyatigin.repository.RepositoryMysqlDB;
import io.lettuce.core.RedisClient;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.ArrayList;
import java.util.List;

import static java.util.Objects.nonNull;

public class Main {
    private final SessionFactory sessionFactory;
    private final RedisClient redisClient;
    private final ObjectMapper mapper;
    private final RepositoryMysqlDB repositoryMysqlDB;
    private final CityDAO cityDAO;
    private final CountryDAO countryDAO;

    public Main() {
        repositoryMysqlDB = new RepositoryMysqlDB();
        sessionFactory = repositoryMysqlDB.getSessionFactory();
        cityDAO = new CityDAO(sessionFactory);
        countryDAO = new CountryDAO(sessionFactory);
        redisClient = prepareRedisClient();
        mapper = new ObjectMapper();
    }

    private RedisClient prepareRedisClient() {
        return null;
    }


    private void shutdown() {
        if (nonNull(sessionFactory)) {
            sessionFactory.close();
        }
        if (nonNull(redisClient)) {
            redisClient.shutdown();
        }
    }
    private List<City> fetchData(Main main) {
        List<City> allCities = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            int totalCities = main.cityDAO.getTotalCities();
            int step=500;
            for (int i = 0; i < totalCities; i+=step) {
                allCities.addAll(main.cityDAO.getCities(i, step));
            }
            session.getTransaction().commit();
            return allCities;
        }
    }
    public static void main(String[] args) {
        Main main = new Main();
        List<City> cityList = main.fetchData(main);
        main.shutdown();
    }
}
