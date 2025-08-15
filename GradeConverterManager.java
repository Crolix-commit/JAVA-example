public class GradeConverterManager {
    private int gradePercentage;
    public void setGradePercentage(int gradePercentage) {
        this.gradePercentage = gradePercentage;
    }
    public boolean isValidGrade() {
        return gradePercentage >= 50 && gradePercentage <= 100;
    }
    public double calculateNumericalEquivalent() {
        if (!isValidGrade()) return 0.0;
        double[][] gradeRanges = {
            {97, 100, 1.00},
            {94, 96, 1.25},
            {91, 93, 1.50},
            {88, 90, 1.75},
            {85, 87, 2.00},
            {83, 84, 2.25},
            {80, 82, 2.50},
            {78, 79, 2.75},
            {75, 77, 3.00},
            {70, 74, 4.00},
            {50, 69, 5.00}
        };
        for (double[] range : gradeRanges) {
            if (gradePercentage >= range[0] && gradePercentage <= range[1]) {
                return range[2];
            }
        }
        return 5.00;
    }
    public String getRemarks() {
        if (!isValidGrade()) return "Invalid Input Grade";
        String[][] remarkRanges = {
            {"97-100", "Excellent"},
            {"94-96", "Excellent"},
            {"91-93", "Very Good"},
            {"88-90", "Very Good"},
            {"85-87", "Good"},
            {"83-84", "Good"},
            {"80-82", "Fair"},
            {"78-79", "Fair"},
            {"75-77", "Passed"},
            {"70-74", "Conditional"},
            {"50-69", "Failed"}
        };
        for (String[] range : remarkRanges) {
            String[] limits = range[0].split("-");
            int lower = Integer.parseInt(limits[0]);
            int upper = limits.length > 1 ? Integer.parseInt(limits[1]) : lower;
            if (gradePercentage >= lower && gradePercentage <= upper) {
                return range[1];
            }
        }
        return "Failed";
    }
}