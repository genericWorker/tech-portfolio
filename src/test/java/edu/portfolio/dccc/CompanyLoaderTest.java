package edu.portfolio.dccc;

import edu.dccc.portfolio.Company;
import edu.dccc.portfolio.CompanyLoader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CompanyLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void loadsValidCsvAndSkipsBlankLines() throws Exception {
        Path csv = tempDir.resolve("companies.csv");
        Files.writeString(csv, """
                rank,name,ticker,founded,market_cap_trillions,employees,country,country_code,products
                1,NVIDIA,NVDA,1993,5.00,29600,United States,US,CUDA|GeForce

                2,SAP,SAP,1972,0.31,105000,Germany,DE,S/4HANA
                """);

        List<Company> loaded = new CompanyLoader().loadCsv(csv);
        assertEquals(2, loaded.size());
        assertEquals("NVIDIA", loaded.get(0).companyName);
        assertEquals("S/4HANA", loaded.get(1).popularProducts);
    }

    @Test
    void rejectsMalformedRowColumnCount() throws Exception {
        Path csv = tempDir.resolve("bad.csv");
        Files.writeString(csv, """
                rank,name,ticker,founded,market_cap_trillions,employees,country,country_code,products
                1,NVIDIA,NVDA,1993,5.00
                """);

        assertThrows(IllegalArgumentException.class, () -> new CompanyLoader().loadCsv(csv));
    }
}