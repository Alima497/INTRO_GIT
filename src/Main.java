class Student {
    public String student_id;
    private String name;
    private String group;
    private double gpa;
    private String number;

    public Student(String student_id, String name, double gpa, String group, String number) {
        this.student_id = student_id;
        setName(name);
        setGroup(group);
        setNumber(number);
        setGpa(gpa);
    }

    public void setNumber(String newNumber) {
        if (number != null &&
                number.matches("[0-9]{10,15}")) {
            this.number = number;
        } else {
            System.out.println("Error: Phone must contain 10-15 digits!");
        }
    }

    public String getNumber() {
        return number;
    }

    public void setGpa(double new_gpa) {
        if (new_gpa >= 0.0 && new_gpa <= 4.0) {
            this.gpa = new_gpa;
            System.out.println("GPA updated successfully!");
        } else {
            System.out.println("Error: GPA must be between 0.0 and 4.0");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setName(String name) {
        if (name != null && name.trim().length() >= 2) {
            this.name = name;
        } else {
            System.out.println("Error: Name must contain at least 2 characters!");
        }
    }

    public String getName() {
        return name;
    }

    public void setGroup(String group) {
        if (group != null && group.trim().length() >= 2) {
            this.group = group;
        } else {
            System.out.println("Error: Group must contain at least 2 characters!");
        }
    }

    public String getGroup() {
        return group;
    }


    public void displayStudentInfo() {
        System.out.println("Student ID: " + student_id);
        System.out.println("Name: " + name);
        System.out.println("GPA: " + gpa);
        System.out.println("Group: " + group);
        System.out.println("--------------------");
    }
}
class University {
    public String university_id;
    private String name;
    private int ranking;
    private String faculty;
    private String location;

    public University(String university_id, String name,
                      int ranking, String faculty, String location) {
        this.university_id = university_id;
        setName(name);
        setRanking(ranking);
        setFaculty(faculty);
        setLocation(location);
    }

    public void setName(String newName) {
        if (newName != null && newName.trim().length() >= 2) {
            this.name = newName;
        } else {
            System.out.println("Error: University name must contain at least 2 characters!");
        }
    }

    public String getName() {
        return name;
    }
    public void setRanking(int newRanking) {
        if (newRanking > 0 && newRanking <= 10000) {
            this.ranking = newRanking;
        } else {
            System.out.println("Error: Ranking must be between 1 and 10000!");
        }
    }

    public int getRanking() {
        return ranking;
    }

    public void setFaculty(String newFaculty) {
        if (newFaculty != null && newFaculty.trim().length() >= 2) {
            this.faculty = newFaculty;
        } else {
            System.out.println("Error: Faculty must contain at least 2 characters!");
        }
    }

    public String getFaculty() {
        return faculty;
    }

    public void setLocation(String newLocation) {
        if (newLocation != null && newLocation.trim().length() >= 2) {
            this.location = newLocation;
        } else {
            System.out.println("Error: Location must contain at least 2 characters!");
        }
    }

    public String getLocation() {
        return location;
    }
    public void displayUniversityInfo() {
        System.out.println("University ID: " + university_id);
        System.out.println("Name: " + name);
        System.out.println("Ranking: " + ranking);
        System.out.println("Faculty: " + faculty);
        System.out.println("Location: " + location);
        System.out.println("--------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        // Create Student Objects
        Student student1 = new Student(
                "S101", "Alice", 3.8, "Comse26", "+996900123333"
        );

        Student student2 = new Student(
                "S102", "Bob", 2.9, "Comse26", "+996999657261"
        );

        student1.displayStudentInfo();
        student2.displayStudentInfo();

        student1.setGpa(5.5);
        student1.setName("A");
        student1.setNumber("12345");
        student1.setGroup("");

        System.out.println("\nAfter validation:");
        student1.displayStudentInfo();

        student1.setGpa(3.9);
        student1.setName("Anna");
        student1.setNumber("+996555123456");
        student1.setGroup("CS-102");

        student1.displayStudentInfo();

        University university1 = new University(
                "U101",
                "Ala-Too International University",
                150,
                "Computer Science",
                "Bishkek"
        );

        University university2 = new University(
                "U102",
                "Kyrgyz National University",
                200,
                "Information Technology",
                "Bishkek"
        );

        university1.displayUniversityInfo();
        university2.displayUniversityInfo();
        university1.setName("A");
        university1.setRanking(-5);
        university1.setFaculty("");
        university1.setLocation(" ");

        System.out.println("\nAfter validation:");
        university1.displayUniversityInfo();
        university1.setName("AIU");
        university1.setRanking(100);
        university1.setFaculty("Software Engineering");
        university1.setLocation("Kyrgyzstan");

        university1.displayUniversityInfo();
        System.out.println("University Name: " + university1.getName());
        System.out.println("University Ranking: " + university1.getRanking());
        System.out.println("University Faculty: " + university1.getFaculty());
    }
}
