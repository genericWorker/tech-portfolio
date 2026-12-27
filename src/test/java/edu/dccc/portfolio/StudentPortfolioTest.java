package edu.dccc.portfolio;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Optional template ideas for extra tests:
// Assert getCompanyName(), getStockSymbol(), getMarketValue(), and getNumberEmployees().
class StudentPortfolioTest {

    @Test
    void companyConstructorAndGettersStoreValues() {
        Company c = new Company(
                "NVIDIA",
                "NVDA",
                1993,
                4.5,
                36_000,
                1,
                "CUDA, GeForce",
                "United States"
        );

        assertEquals("NVIDIA", c.getCompanyName());
        assertEquals("NVDA", c.getStockSymbol());
        assertEquals(4.5, c.getMarketValue(), 1e-6);
        assertEquals(36_000, c.getNumberEmployees());
    }

    @Test
    void totalMarketCapAddsTwoCompanies() {
        List<Company> companies = new ArrayList<>();
        companies.add(new Company("A", "AAA", 2000, 1.5, 1000, 1, "App", "USA"));
        companies.add(new Company("B", "BBB", 2001, 2.5, 2000, 2, "Cloud", "USA"));

        PortfolioAnalyzer analyzer = new PortfolioAnalyzer();
        double total = analyzer.totalMarketCapTrillions(companies);

        assertEquals(4.0, total, 1e-6);
    }
}