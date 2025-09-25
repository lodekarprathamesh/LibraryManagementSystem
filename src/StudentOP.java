import javax.xml.crypto.Data;
import java.sql.*;

public class StudentOP {

    public void addStudent(Student newStudent){
        String sql = "INSERT INTO student (userId,name,course) VALUES (?,?,?)";
        try (Connection con = DatabaseConnection.getDatabaseConnection();
            PreparedStatement state = con.prepareStatement(sql)) {

            state.setString(1,newStudent.getUserId());
            state.setString(2,newStudent.getName());
            state.setString(3,newStudent.getCourse());

            state.executeUpdate();
            System.out.println("Student added successfully");

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void getAllStudents(){
        String sql = "select * from student";

        try(Connection con = DatabaseConnection.getDatabaseConnection();
            Statement state = con.createStatement();
            ResultSet rs = state.executeQuery(sql)){

            System.out.printf("%-5s %-15s %-10s%n", "ID:", "Name", "Courses");

            // Print a separator line
            System.out.printf("%-5s %-15s %-10s%n", "----", "---------------", "----------");

            while(rs.next()){

                String id= rs.getString("userId");
                String name = rs.getString("name");
                String course = rs.getString("course");
                System.out.printf("%-5s %-15s %-10s%n", id, name, course);
//
//                System.out.println("[Student] ID: " + rs.getString("userId") +
//                        ", Name: " + rs.getString("name") +
//                        ", Course: " + rs.getString("course"));
            }

        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void updateStudent(String stuId,String newName,String newCourse){
        String sql = "UPDATE student SET name = ? , course = ? WHERE userId = ?";

        try (Connection con = DatabaseConnection.getDatabaseConnection();
             PreparedStatement state = con.prepareStatement(sql)) {

            state.setString(1,newName);
            state.setString(2,newCourse);
            state.setString(3,stuId);

            state.executeUpdate();
            System.out.println("Student updated successfully");

        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void deleteStudent(String stuId){
        String sql = "DELETE FROM student WHERE userId = ?";

        try (Connection con = DatabaseConnection.getDatabaseConnection();
             PreparedStatement state = con.prepareStatement(sql)) {

            state.setString(1,stuId);

            state.executeUpdate();
            System.out.println("Student deleted successfully");

        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }
}
