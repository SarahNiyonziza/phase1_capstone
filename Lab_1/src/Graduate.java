
    import java.util.List;


    class Graduate extends Student {
        private String program; // e.g., "MS Computer Science", "PhD Artificial Intelligence"
        private String advisor;
        private String thesisTitle;

        // Constructor
        public Graduate(String id, String name, String email, String program, String advisor) {
            super(id, name, email, "Graduate");
            this.program = program;
            this.advisor = advisor;
        }

        // Getters and Setters
        public String getProgram() {
            return program;
        }

        public void setProgram(String program) {
            this.program = program;
        }

        public String getAdvisor() {
            return advisor;
        }

        public void setAdvisor(String advisor) {
            this.advisor = advisor;
        }

        public String getThesisTitle() {
            return thesisTitle;
        }

        public void setThesisTitle(String thesisTitle) {
            this.thesisTitle = thesisTitle;
        }

        /**
         * Calculate GPA for graduate students using weighted average
         * Recent grades (last half) have 60% weight
         * Earlier grades (first half) have 40% weight
         * This reflects improvement and recent performance
         * @return GPA as double
         */
        @Override
        public double calculateGPA() {
            List<Double> grades = getGrades();
            if (grades.isEmpty()) {
                return 0.0;
            }

            // For graduate students, use weighted calculation
            // Recent grades matter more
            int totalGrades = grades.size();
            int midpoint = totalGrades / 2;

            double earlySum = 0.0;
            double recentSum = 0.0;

            // First half of grades (earlier courses)
            for (int i = 0; i < midpoint; i++) {
                earlySum += grades.get(i);
            }

            // Second half of grades (recent courses)
            for (int i = midpoint; i < totalGrades; i++) {
                recentSum += grades.get(i);
            }

            // Calculate weighted GPA
            if (midpoint == 0) {
                // All grades are "recent"
                return recentSum / totalGrades;
            } else if (midpoint == totalGrades) {
                // All grades are "early" (shouldn't happen, but safe check)
                return earlySum / totalGrades;
            } else {
                // Weighted: 40% early grades, 60% recent grades
                double earlyAvg = earlySum / midpoint;
                double recentAvg = recentSum / (totalGrades - midpoint);
                return (earlyAvg * 0.4) + (recentAvg * 0.6);
            }
        }

        /**
         * Check if graduate student is in good standing
         * Graduate students must maintain GPA >= 3.0
         * @return true if in good standing
         */
        public boolean isInGoodStanding() {
            return calculateGPA() >= 3.0;
        }

        @Override
        public String toString() {
            return super.toString() + ", Program: " + program +
                    ", Advisor: " + advisor + ", Good Standing: " +
                    (isInGoodStanding() ? "Yes" : "No");
        }
    }

