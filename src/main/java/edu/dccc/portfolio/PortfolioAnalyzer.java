package edu.dccc.portfolio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PortfolioAnalyzer {

    public List<Company> sortByMarketCapDesc(List<Company> companies) {
        if (companies == null || companies.isEmpty()) {
            return new ArrayList<>();
        }
        List<Company> sorted = new ArrayList<>(companies);
        sorted.sort(Comparator.comparingDouble((Company c) -> c.marketValue).reversed());
        return sorted;
    }

    public double totalMarketCapTrillions(List<Company> companies) {
        if (companies == null || companies.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Company company : companies) {
            total += company.marketValue;
        }
        return total;
    }
}