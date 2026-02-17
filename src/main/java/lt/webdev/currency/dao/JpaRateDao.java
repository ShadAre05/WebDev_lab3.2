package lt.webdev.currency.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import lt.webdev.currency.entity.CurrencyRate;

import java.util.List;

@Repository
public class JpaRateDao {
    @PersistenceContext
    private EntityManager em;

    public List<CurrencyRate> findAll() {
        return em.createQuery("SELECT r FROM CurrencyRate r", CurrencyRate.class)
                .getResultList();
    }

    public CurrencyRate findById(Long id) {
        return em.find(CurrencyRate.class, id);
    }

    public void save(CurrencyRate rate) {
        em.persist(rate);
    }

    public CurrencyRate update(CurrencyRate rate) {
        return em.merge(rate);
    }

    public void delete(Long id) {
        CurrencyRate rate = em.find(CurrencyRate.class, id);
        if (rate != null) {
            em.remove(rate);
        }
    }
}
