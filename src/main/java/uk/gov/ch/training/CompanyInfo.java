package uk.gov.ch.training;

public class CompanyInfo {

    private boolean meetsTwoCriteria(
            int turnover, int balanceSheet, int employees, int turnoverMax, int balanceSheetMax, int employeesMax) {
        int criteria = 0;

        if (turnover <= turnoverMax) {
            criteria += 1;
        }
        if (balanceSheet <= balanceSheetMax) {
            criteria += 1;
        }
        if (employees <= employeesMax) {
            criteria += 1;
        }

        return criteria >= 2;
    }

    public CompanySizes calculateCompanySize(int turnover, int balanceSheet, int employees) {
        if (meetsTwoCriteria(turnover, balanceSheet, employees, 1_000_000, 500_000, 10)) {
            return CompanySizes.MICRO_ENTITY;
        }

        if (meetsTwoCriteria(turnover, balanceSheet, employees, 15_000_000, 7_500_000, 50)) {
            return CompanySizes.SMALL;
        }

        if (meetsTwoCriteria(turnover, balanceSheet, employees, 54_000_000, 27_000_000, 250)) {
            return CompanySizes.MEDIUM;
        }

        return CompanySizes.STANDARD;
    }
}
