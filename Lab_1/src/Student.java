import java.util.List;
import java.util.ArrayList;



class Student extends Person {
    private String level;
    private final List<Double> grades;

    public Student(String id, String name, String email, String level) {
        super(id, name, email);
        this.level = level;
        this.grades = new ArrayList<>();
    }

    public void addGrade(double grade) {

        grades.add(grade);
    }

    public List<Double> getGrades()
    {

        return grades;
    }

    public String getLevel() {

        return level;
    }
    public void setLevel(String level) {

        this.level = level;
    }

    public double calculateGPA() {
        if (grades.isEmpty())
            return 0.0;
        double sum = 0;
        for (double g : grades)
            sum += g;
        return sum / grades.size();
    }

    @Override
    public String toString() {
        return super.toString() + ", Level: " + level + ", GPA: " + calculateGPA();

    }
}