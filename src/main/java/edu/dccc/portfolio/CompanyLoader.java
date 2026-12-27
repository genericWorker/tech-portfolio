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

        if (lines.isEmpty()) {
            return companies;
        }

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

        String companyName = parts[0].trim();
        String stockSymbol = parts[1].trim();
        int yearFounded = Integer.parseInt(parts[2].trim());
        double marketValue = Double.parseDouble(parts[3].trim());
        int numberEmployees = Math.toIntExact(Long.parseLong(parts[4].trim()));
        int rank = Integer.parseInt(parts[5].trim());
        String popularProducts = parts[6].replace("|", ", ").trim();
        String country = parts[7].trim();
        // parts[8] is sector; keep or pass if you add a 9-arg Company constructor.

        return new Company(
                companyName,
                stockSymbol,
                yearFounded,
                marketValue,
                numberEmployees,
                rank,
                popularProducts,
                country
        );
    }
}