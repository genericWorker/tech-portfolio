package edu.dccc.portfolio;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;

public class PortfolioApp {
    public static void main(String[] args) throws IOException {
        Path csvPath = Path.of("data/companies.csv");
        Path outPath = Path.of("target/report.html");

        CompanyLoader loader = new CompanyLoader();
        List<Company> companies = loader.loadCsv(csvPath);

        PortfolioAnalyzer analyzer = new PortfolioAnalyzer();
        List<Company> ranked = analyzer.sortByMarketCapDesc(companies);
        double totalCap = analyzer.totalMarketCapTrillions(ranked);

        new HtmlReportWriter().write(ranked, totalCap, outPath);
        System.out.println("Wrote report to " + outPath.toAbsolutePath());
        URI reportUri = outPath.toAbsolutePath().toUri();
        System.out.println("Report: " + reportUri);
    }
}