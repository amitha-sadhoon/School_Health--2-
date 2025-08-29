import java.util.Date;

public class student {
    private int studentId;
    private String studentName;
    private Date dateOfBirth;
    private String gender;
    public String email;
    private boolean isSick;

    // Constructors
    public student() {
    }

    public student(int studentId, String studentName, Date dateOfBirth, String gender, int gradeLevel) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;

    }

    // Getters and setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // Additional methods as needed (e.g., toString, equals, hashCode)
}
