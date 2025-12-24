import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UniversityDAO implements UniversityDAOint {
    private List<Student> students = new ArrayList<>();

    @Override
    public List<Student> getAllStudents() {
        try {
            Statement statement =
                    ConnectionDB.getConnection().createStatement();

            ResultSet resultSet = statement.executeQuery("select * from Student");
            while (resultSet.next()) {

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String surname = resultSet.getString("surname");
                LocalDate birthday =
                        resultSet.getDate("birthday").toLocalDate();
                students.add(new Student(id, name, surname,
                        birthday));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return students;
    }

    @Override
    public void addStudent(Student student) {
        try {
            Statement statement =
                    ConnectionDB.getConnection().createStatement();
            String query = "insert into Student values(null,'" +
                    student.getName() + "','"
                    + student.getSurname() + "','" +
                    student.getBirthday() + "')";
            statement.executeUpdate(query);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateStudent(Student student) {
        try {
            Statement statement =
                    ConnectionDB.getConnection().createStatement();
            String query = "update Student set name='" +
                    student.getName() + "', surname='"
                    + student.getSurname() + "', birthday='" +
                    student.getBirthday()
                    + "' where id=" + student.getId();
            statement.executeUpdate(query);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteStudent(int studentid) {
        try {
            Statement statement =
                    ConnectionDB.getConnection().createStatement();
            String query = "delete from Student where id=" +
                    studentid;
            statement.executeUpdate(query);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Student> Filter() {
        List<Student> allStudents = getAllStudents();
        List<Student> studentsToDelete = new ArrayList<>();

        for (Student student : allStudents) {
            // Check if age is less than 22 AND name is a palindrome
            if (student.getAge() < 22 && isPalindrome(student.getName()))
            {
                studentsToDelete.add(student);
            }
        }

        // Delete the students from database
        for (Student student : studentsToDelete) {
            deleteStudent(student.getId());
        }

        // Return the remaining students (not the deleted ones)
        List<Student> remainingStudents = getAllStudents();
        return remainingStudents;
    }

    private boolean isPalindrome(String name) {
        // Convert to lowercase for case-insensitive comparison
        String lowerName = name.toLowerCase();

        // Remove non-letter characters and check if it's a palindrome
        StringBuilder cleanName = new StringBuilder();
        for (int i = 0; i < lowerName.length(); i++) {
            char c = lowerName.charAt(i);
            if (Character.isLetter(c)) {
                cleanName.append(c);
            }
        }

        String cleanString = cleanName.toString();
        int length = cleanString.length();

        // Check if string reads the same backward as forward
        for (int i = 0; i < length / 2; i++) {
            if (cleanString.charAt(i) != cleanString.charAt(length - 1 -
                    i)) {
                return false;
            }
        }

        return true;
    }
}