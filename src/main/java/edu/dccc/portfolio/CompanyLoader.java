package edu.dccc.portfolio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CompanyLoader {

    public List<Company> loadCsv(Path csvPath) throws IOException {
        List<Company> companies = new ArrayList<>();
        List<String> lines = Files.readAllLines(csvPath, StandardCharsets.UTF_8);

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (!line.isEmpty()) {
                companies.add(parseLine(line, i + 1));
            }
        }
        return companies;
    }

    private Company parseLine(String line, int lineNumber) {
        String[] parts = line.split(",", -1);
        if (parts.length != 9) {
            throw new IllegalArgumentException(
                    "Line " + lineNumber + ": expected 9 CSV columns, got " + parts.length
            );
        }

        int rank = Integer.parseInt(parts[0].trim());
        String companyName = parts[1].trim();
        String stockSymbol = parts[2].trim();
        int yearFounded = Integer.parseInt(parts[3].trim());
        double marketValue = Double.parseDouble(parts[4].trim());
        long numberEmployees = Long.parseLong(parts[5].trim()); // adjust Company ctor if int
        // parts[6] is intentionally skipped if your schema has an unused/extra field; confirm column order
        String country = parts[7].trim();
        String popularProducts = parts[8].replace("|", ", ").trim();

        return new Company(
                companyName,
                stockSymbol,
                yearFounded,
                marketValue,
                (int) numberEmployees, // or update Company to accept long
                rank,
                popularProducts,
                country
        );
    }
}