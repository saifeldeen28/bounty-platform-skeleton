package domain.entities;

public class FacultyMember extends User {
    private String universityName;
    private String courseName;
    private List<Student> students;

    public FacultyMember() {
        this.students = new ArrayList<>();
    }

}

