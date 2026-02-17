package lt.webdev.currency.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "currency_rates")

@Getter @Setter
public class CurrencyRate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String currency;
    private double rate;

    // Many Rates -> One Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    public CurrencyRate() {}

    public CurrencyRate(String currency, double rate, Category category) {
        this.currency = currency;
        this.rate = rate;
        this.category = category;
    }
}
