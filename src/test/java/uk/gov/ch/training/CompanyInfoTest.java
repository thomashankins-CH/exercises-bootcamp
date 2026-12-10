package uk.gov.ch.training;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CompanyInfoTest {

    @ParameterizedTest
    @CsvSource({"1_000_001, 500_000, 10", "1_000_000, 500_001, 10", "1_000_000, 500_000, 11"})
    public void microEntity(int turnover, int balanceSheet, int employees) {
        CompanyInfo company = new CompanyInfo();
        assertEquals(CompanySizes.MICRO_ENTITY, company.calculateCompanySize(turnover, balanceSheet, employees));
    }

    @ParameterizedTest
    @CsvSource({"15_000_001, 7_500_000, 50", "15_000_000, 7_500_001, 50", "15_000_000, 7_500_000, 51"})
    public void smallCompany(int turnover, int balanceSheet, int employees) {
        CompanyInfo company = new CompanyInfo();
        assertEquals(CompanySizes.SMALL, company.calculateCompanySize(turnover, balanceSheet, employees));
    }

    @ParameterizedTest
    @CsvSource({"54_000_001, 27_000_000, 250", "54_000_000, 27_000_001, 250", "54_000_000, 27_000_000, 251"})
    public void mediumCompany(int turnover, int balanceSheet, int employees) {
        CompanyInfo company = new CompanyInfo();
        assertEquals(CompanySizes.MEDIUM, company.calculateCompanySize(turnover, balanceSheet, employees));
    }

    @Test
    public void standardCompany() {
        CompanyInfo company = new CompanyInfo();
        int turnover = 54_000_001;
        int balanceSheet = 27_000_001;
        int employees = 250;

        assertEquals(CompanySizes.STANDARD, company.calculateCompanySize(turnover, balanceSheet, employees));
    }

}
