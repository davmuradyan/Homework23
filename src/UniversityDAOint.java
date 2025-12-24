import java.util.List;

public interface UniversityDAOint {
    List<Student>getAllStudents();
    void   addStudent(Student student);
    void  updateStudent(Student student);
    void deleteStudent(int studentid);
    List<Student> Filter();
}
