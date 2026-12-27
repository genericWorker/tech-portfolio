package edu.dccc.portfolio;

import java.util.ArrayList;
import java.util.List;

public class Company {
    public String companyName;
    public String stockSymbol;
    public int yearFounded;
    public double marketValue;      // trillion USD
    public int numberEmployees;
    public int rank;
    public String popularProducts;  // list separated by commas
    public String country;

    public Company() {
    }

    public Company(
            String companyName,
            String stockSymbol,
            int yearFounded,
            double marketValue,
            int numberEmployees,
            int rank,
            String popularProducts,
            String country
    ) {
        this.companyName = companyName;
        this.stockSymbol = stockSymbol;
        this.yearFounded = yearFounded;
        this.marketValue = marketValue;
        this.numberEmployees = numberEmployees;
        this.rank = rank;
        this.popularProducts = popularProducts;
        this.country = country;
    }

    public List<String> getProductList() {
        List<String> result = new ArrayList<>();
        if (popularProducts == null || popularProducts.isBlank()) {
            return result;
        }
        for (String item : popularProducts.split(",")) {
            String trimmed = item.trim();
            if (!trimmed.isEmpty()) {
                result.add(trimmed);
            }
        }
        return result;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getYearFounded() {
        return yearFounded;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public int getNumberEmployees() {
        return numberEmployees;
    }

    public int getRank() {
        return rank;
    }

    public String getPopularProducts() {
        return popularProducts;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return "Company{" +
                "companyName='" + companyName + '\'' +
                ", stockSymbol='" + stockSymbol + '\'' +
                ", yearFounded=" + yearFounded +
                ", marketValue=" + marketValue +
                ", numberEmployees=" + numberEmployees +
                ", rank=" + rank +
                ", popularProducts='" + popularProducts + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}