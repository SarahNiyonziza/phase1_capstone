
    import java.util.List;

    /**
     * Undergraduate student class - extends Student
     * Uses standard 4.0 GPA scale (simple average)
     */
    class Undergraduate extends Student {
        private String major;
        private int year; // 1 = Freshman, 2 = Sophomore, 3 = Junior, 4 = Senior

        // Constructor
        public Undergraduate(String id, String name, String email, String major, int year) {
            super(id, name, email, "Undergraduate");
            this.major = major;
            this.year = year;
        }

        // Getters and Setters
        public String getMajor() {
            return major;
        }

        public void setMajor(String major) {
            this.major = major;
        }

        public int getYear() {
            return year;
        }

        public void setYear(int year) {
            this.year = year;
        }

        /**
         * Calculate GPA for undergraduates using simple average
         * Standard 4.0 scale (unweighted)
         * @return GPA as double
         */
        @Override
        public double calculateGPA() {
            List<Double> grades = getGrades();
            if (grades.isEmpty()) {
                return 0.0;
            }

            double sum = 0.0;
            for (double grade : grades) {
                sum += grade;
            }

            // Simple average for undergraduates
            return sum / grades.size();
        }

        @Override
        public String toString() {
            return super.toString() + ", Major: " + major + ", Year: " + year;
        }
    }


