package edu.dccc.portfolio;

import edu.dccc.portfolio.Company;
import edu.dccc.portfolio.PortfolioAnalyzer;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PortfolioAnalyzerTest {

    private Company makeCompany(
            String name,
            String symbol,
            int founded,
            double marketValue,
            int employees,
            int rank,
            String products,
            String country
    ) {
        return new Company(name, symbol, founded, marketValue, employees, rank, products, country);
    }

    @Test
    void smokeTestTotalMarketCap() {
        List<Company> sample = List.of(
                makeCompany("NVIDIA", "NVDA", 1993, 5.0, 29_600, 1, "CUDA", "USA"),
                makeCompany("Apple", "AAPL", 1976, 3.5, 161_000, 2, "iPhone", "USA")
        );

        PortfolioAnalyzer analyzer = new PortfolioAnalyzer();
        assertEquals(8.5, analyzer.totalMarketCapTrillions(sample), 1e-6);
    }

    @Test
    void sortByMarketCapDescOrdersHighestFirstWithoutMutatingInput() {
        Company apple = makeCompany("Apple", "AAPL", 1976, 3.5, 161_000, 2, "iPhone, Mac", "USA");
        Company nvidia = makeCompany("NVIDIA", "NVDA", 1993, 5.0, 29_600, 1, "CUDA, GeForce", "USA");
        List<Company> input = new ArrayList<>(List.of(apple, nvidia));

        PortfolioAnalyzer analyzer = new PortfolioAnalyzer();
        List<Company> sorted = analyzer.sortByMarketCapDesc(input);

        assertNotSame(input, sorted);
        assertEquals("NVDA", sorted.get(0).stockSymbol);
        assertEquals("AAPL", sorted.get(1).stockSymbol);
        assertEquals("AAPL", input.get(0).stockSymbol);
    }

    @Test
    void sortByMarketCapDescHandlesTiesAndSingleElement() {
        Company single = makeCompany("Solo", "SOLO", 2010, 1.25, 500, 1, "App", "USA");
        PortfolioAnalyzer analyzer = new PortfolioAnalyzer();
        List<Company> oneResult = analyzer.sortByMarketCapDesc(List.of(single));
        assertEquals(1, oneResult.size());
        assertEquals("SOLO", oneResult.get(0).stockSymbol);

        Company firstTie = makeCompany("Alpha", "ALPH", 2001, 2.5, 1000, 1, "A", "USA");
        Company secondTie = makeCompany("Beta", "BETA", 2002, 2.5, 2000, 2, "B", "USA");
        List<Company> tiedResult = analyzer.sortByMarketCapDesc(List.of(firstTie, secondTie));
        assertEquals(2, tiedResult.size());
        assertEquals(2.5, tiedResult.get(0).marketValue, 1e-6);
        assertEquals(2.5, tiedResult.get(1).marketValue, 1e-6);
    }

    @Test
    void emptyAndNullListsReturnSafeDefaults() {
        PortfolioAnalyzer analyzer = new PortfolioAnalyzer();

        assertEquals(0.0, analyzer.totalMarketCapTrillions(List.of()), 1e-6);
        assertEquals(0.0, analyzer.totalMarketCapTrillions(null), 1e-6);
        assertTrue(analyzer.sortByMarketCapDesc(List.of()).isEmpty());
        assertTrue(analyzer.sortByMarketCapDesc(null).isEmpty());
    }

    @Test
    void totalMarketCapHandlesDecimalFractionsAndZeroEmployees() {
        List<Company> companies = List.of(
                makeCompany("One", "ONE", 1990, 0.34, 0, 1, "Chip", "NL"),
                makeCompany("Two", "TWO", 1980, 0.31, 10_000, 2, "Cloud", "DE"),
                makeCompany("Three", "THR", 2000, 1.05, 77_000, 3, "Foundry", "TW")
        );

        PortfolioAnalyzer analyzer = new PortfolioAnalyzer();
        assertEquals(1.70, analyzer.totalMarketCapTrillions(companies), 1e-6);
    }

    @Test
    void productListTrimsWhitespaceAndHandlesNullOrBlankInput() {
        Company trimmed = makeCompany("Acme", "ACME", 2000, 0.2, 0, 3, " Cloud , , AI ", "USA");
        Company blank = makeCompany("Blank", "BLNK", 2005, 0.1, 10, 4, "   ", "USA");
        Company nullProducts = makeCompany("NullProd", "NPRD", 2010, 0.1, 10, 5, null, "USA");

        assertEquals(List.of("Cloud", "AI"), trimmed.getProductList());
        assertTrue(blank.getProductList().isEmpty());
        assertTrue(nullProducts.getProductList().isEmpty());
        assertEquals(0.4, new PortfolioAnalyzer().totalMarketCapTrillions(List.of(trimmed, blank, nullProducts)), 1e-6);
    }
}