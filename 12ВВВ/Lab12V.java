class Student implements Cloneable {

    protected String name;
    protected double[] grades;

    public Student(String name, double[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public double calculateGPA() {

        double sum = 0;

        for (double g : grades) {
            sum += (g / 25.0);
        }

        return sum / grades.length;
    }

    public boolean isGraduated() {
        return false;
    }

    public String getType() {
        return "Student";
    }

    public void printResult() {

        double gpa = calculateGPA();

        System.out.println("Ner: " + name);
        System.out.println("Torol: " + getType());

        System.out.printf(
            "Golch dun: %.2f\n",
            gpa
        );

        System.out.println(
            "Graduated: " +
            (isGraduated() ? "Yes" : "No")
        );

        System.out.println();
    }

    @Override
    public Student clone() {

        try {
            return (Student) super.clone();

        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}

class BachelorStudent extends Student {

    public BachelorStudent(
        String name,
        double[] grades
    ) {
        super(name, grades);
    }

    @Override
    public boolean isGraduated() {
        return calculateGPA() >= 2.0;
    }

    @Override
    public String getType() {
        return "Bachelor";
    }
}

class MasterStudent extends Student {

    public MasterStudent(
        String name,
        double[] grades
    ) {
        super(name, grades);
    }

    @Override
    public boolean isGraduated() {
        return calculateGPA() >= 3.0;
    }

    @Override
    public String getType() {
        return "Master";
    }
}

class DoctorStudent extends Student {

    public DoctorStudent(
        String name,
        double[] grades
    ) {
        super(name, grades);
    }

    @Override
    public boolean isGraduated() {
        return calculateGPA() >= 3.6;
    }

    @Override
    public String getType() {
        return "Doctor";
    }
}

public class Lab12V {

    public static void main(String[] args) {

        double[] grades1 = {40, 50, 45};
        double[] grades2 = {85, 90, 88};
        double[] grades3 = {95, 92, 96};

        Student s1 =
            new BachelorStudent("Bat", grades1);

        Student s2 =
            new MasterStudent("Bold", grades2);

        Student s3 =
            new DoctorStudent("Saraa", grades3);

        // Prototype clone
        Student copy1 = s1.clone();
        Student copy2 = s2.clone();
        Student copy3 = s3.clone();

        System.out.println(
            "Lab 12V - Prototype Pattern"
        );

        copy1.printResult();
        copy2.printResult();
        copy3.printResult();
    }
}