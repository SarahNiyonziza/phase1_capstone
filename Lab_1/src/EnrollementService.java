
    import java.util.*;


    class EnrollmentService {

        // MAP: Course code -> List of enrolled students
        private Map<String, List<Student>> courseEnrollments;

        // MAP: Course code -> Instructor assigned
        private Map<String, Instructor> instructorAssignments;

        // SET: All unique students in the system (no duplicates)
        private Set<Student> allStudents;

        // MAP: Student ID -> Set of course codes they're enrolled in
        private Map<String, Set<String>> studentCourses;

        // Constructor
        public EnrollmentService() {
            this.courseEnrollments = new HashMap<>();
            this.instructorAssignments = new HashMap<>();
            this.allStudents = new HashSet<>();
            this.studentCourses = new HashMap<>();
        }

        /**
         * Enroll a student in a course
         * Uses List to maintain order of enrollment
         */
        public void enrollStudent(String courseCode, Student student) {
            // Add to course enrollments (List)
            courseEnrollments.putIfAbsent(courseCode, new ArrayList<>());
            List<Student> enrolledStudents = courseEnrollments.get(courseCode);

            if (!enrolledStudents.contains(student)) {
                enrolledStudents.add(student);
                System.out.println("✓ Enrolled " + student.getName() + " in " + courseCode);
            } else {
                System.out.println("✗ " + student.getName() + " is already enrolled in " + courseCode);
            }

            // Add to all students set (prevents duplicates)
            allStudents.add(student);

            // Track which courses the student is enrolled in (Set - no duplicate courses)
            studentCourses.putIfAbsent(student.getId(), new HashSet<>());
            studentCourses.get(student.getId()).add(courseCode);
        }

        /**
         * Assign an instructor to a course
         * Uses Map for quick lookup
         */
        public void assignInstructor(String courseCode, Instructor instructor) {
            instructorAssignments.put(courseCode, instructor);
            System.out.println("✓ Assigned " + instructor.getName() + " to teach " + courseCode);
        }

        /**
         * Get all students enrolled in a course
         * Returns List (maintains enrollment order)
         */
        public List<Student> getCourseRoster(String courseCode) {
            return courseEnrollments.getOrDefault(courseCode, new ArrayList<>());
        }

        /**
         * Get instructor assigned to a course
         * Uses Map for O(1) lookup
         */
        public Instructor getInstructor(String courseCode) {
            return instructorAssignments.get(courseCode);
        }

        /**
         * Get all courses a student is enrolled in
         * Returns Set (no duplicates)
         */
        public Set<String> getStudentCourses(String studentId) {
            return studentCourses.getOrDefault(studentId, new HashSet<>());
        }

        /**
         * Get total number of unique students
         * Uses Set to ensure uniqueness
         */
        public int getTotalUniqueStudents() {
            return allStudents.size();
        }

        /**
         * Drop a student from a course
         */
        public void dropStudent(String courseCode, Student student) {
            List<Student> enrolledStudents = courseEnrollments.get(courseCode);
            if (enrolledStudents != null && enrolledStudents.remove(student)) {
                System.out.println("✓ Dropped " + student.getName() + " from " + courseCode);

                // Remove from student's course set
                Set<String> courses = studentCourses.get(student.getId());
                if (courses != null) {
                    courses.remove(courseCode);
                }
            } else {
                System.out.println("✗ " + student.getName() + " is not enrolled in " + courseCode);
            }
        }

        /**
         * Show detailed roster for a course
         */
        public void showDetailedRoster(String courseCode) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("COURSE ROSTER: " + courseCode);
            System.out.println("=".repeat(60));

            Instructor instructor = getInstructor(courseCode);
            System.out.println("Instructor: " + (instructor != null ? instructor.getName() : "Not Assigned"));

            List<Student> students = getCourseRoster(courseCode);
            System.out.println("Total Enrolled: " + students.size());
            System.out.println("\nStudents:");

            int count = 1;
            for (Student student : students) {
                System.out.println("  " + count + ". " + student.getName() +
                        " (" + student.getLevel() + ") - GPA: " +
                        String.format("%.2f", student.calculateGPA()));
                count++;
            }
            System.out.println("=".repeat(60));
        }

        /**
         * Show all courses and their enrollment counts
         */
        public void showAllCourseStats() {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("ALL COURSE STATISTICS");
            System.out.println("=".repeat(60));

            for (Map.Entry<String, List<Student>> entry : courseEnrollments.entrySet()) {
                String courseCode = entry.getKey();
                int enrollmentCount = entry.getValue().size();
                Instructor instructor = getInstructor(courseCode);

                System.out.println(courseCode + ": " + enrollmentCount + " students | Instructor: " +
                        (instructor != null ? instructor.getName() : "TBD"));
            }

            System.out.println("\nTotal Unique Students in System: " + getTotalUniqueStudents());
            System.out.println("=".repeat(60));
        }

        /**
         * Show all courses for a specific student
         */
        public void showStudentSchedule(Student student) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("STUDENT SCHEDULE: " + student.getName());
            System.out.println("=".repeat(60));

            Set<String> courses = getStudentCourses(student.getId());

            if (courses.isEmpty()) {
                System.out.println("No courses enrolled.");
            } else {
                System.out.println("Enrolled in " + courses.size() + " course(s):");
                int count = 1;
                for (String courseCode : courses) {
                    Instructor instructor = getInstructor(courseCode);
                    System.out.println("  " + count + ". " + courseCode +
                            " (Instructor: " + (instructor != null ? instructor.getName() : "TBD") + ")");
                    count++;
                }
            }
            System.out.println("=".repeat(60));
        }

        /**
         * Find all courses taught by a specific instructor
         * Returns Set of course codes
         */
        public Set<String> getInstructorCourses(String instructorId) {
            Set<String> courses = new HashSet<>();

            for (Map.Entry<String, Instructor> entry : instructorAssignments.entrySet()) {
                if (entry.getValue().getId().equals(instructorId)) {
                    courses.add(entry.getKey());
                }
            }

            return courses;
        }

        /**
         * Get statistics for undergraduate vs graduate students
         */
        public void showStudentTypeStatistics() {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("STUDENT TYPE STATISTICS");
            System.out.println("=".repeat(60));

            int undergraduateCount = 0;
            int graduateCount = 0;

            for (Student student : allStudents) {
                if (student instanceof Undergraduate) {
                    undergraduateCount++;
                } else if (student instanceof Graduate) {
                    graduateCount++;
                }
            }

            System.out.println("Undergraduate Students: " + undergraduateCount);
            System.out.println("Graduate Students: " + graduateCount);
            System.out.println("Total Students: " + allStudents.size());
            System.out.println("=".repeat(60));
        }
    }


