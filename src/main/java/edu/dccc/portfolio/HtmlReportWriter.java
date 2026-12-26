package edu.dccc.portfolio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class HtmlReportWriter {

    public void write(List<Company> companies, double totalCap, Path outPath) throws IOException {
        String template = loadTemplate();

        long totalEmployees = 0;
        StringBuilder rows = new StringBuilder();

        for (Company c : companies) {
            totalEmployees += c.numberEmployees;

            double capPerEmpMillions = c.numberEmployees > 0
                    ? (c.marketValue * 1_000_000.0) / c.numberEmployees
                    : 0.0;

            StringBuilder pills = new StringBuilder();
            for (String product : c.getProductList()) {
                pills.append("<span class=\"pill\">")
                        .append(escape(product))
                        .append("</span>");
            }

            rows.append("""
                    <tr>
                      <td class="num">%d</td>
                      <td>
                        <div class="name">%s</div>
                        <div class="sub">Founded %d</div>
                      </td>
                      <td><span class="badge ticker">%s</span></td>
                      <td><span class="badge country">%s</span></td>
                      <td class="num">$%.3fT</td>
                      <td class="num">%,d</td>
                      <td class="num">$%.2fM</td>
                      <td>%s</td>
                    </tr>
                    """.formatted(
                    c.rank,
                    escape(c.companyName),
                    c.yearFounded,
                    escape(c.stockSymbol),
                    escape(c.country),
                    c.marketValue,
                    c.numberEmployees,
                    capPerEmpMillions,
                    pills.toString()
            ));
        }

        String html = template
                .replace("{{COUNT}}", String.valueOf(companies.size()))
                .replace("{{TOTAL_CAP}}", "$%.3fT".formatted(totalCap))
                .replace("{{TOTAL_EMPLOYEES}}", "%,d".formatted(totalEmployees))
                .replace("{{ROWS}}", rows.toString());

        if (outPath.getParent() != null) {
            Files.createDirectories(outPath.getParent());
        }
        Files.writeString(outPath, html);
    }

    private String loadTemplate() throws IOException {
        Path diskPath = Path.of("src/main/resources/report-template.html");
        if (Files.exists(diskPath)) {
            return Files.readString(diskPath);
        }
        try (InputStream in = HtmlReportWriter.class.getResourceAsStream("/report-template.html")) {
            if (in == null) {
                throw new IOException("Missing report-template.html on classpath or in src/main/resources");
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static String escape(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }
}