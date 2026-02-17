CREATE TABLE currency_rates (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                currency VARCHAR(10) NOT NULL,
                                rate DOUBLE NOT NULL,
                                category VARCHAR(50)
);