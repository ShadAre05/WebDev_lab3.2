package lt.webdev.currency.service;

import lt.webdev.currency.entity.CurrencyRate;
import lt.webdev.currency.repository.CurrencyRateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RateService {

    private final CurrencyRateRepository repo;

    public RateService(CurrencyRateRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<CurrencyRate> getAll() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public CurrencyRate getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public CurrencyRate create(CurrencyRate rate) {
        return repo.save(rate);
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
