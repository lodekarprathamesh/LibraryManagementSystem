import java.sql.*;

public class LibrarianOP {

    public void addLibrarian(Librarian newLibrarian) {
        String sql = "INSERT INTO librarian (userId,name,department) VALUES (?,?,?)";
        try (Connection con = DatabaseConnection.getDatabaseConnection();
             PreparedStatement state = con.prepareStatement(sql)) {

            state.setString(1, newLibrarian.getUserId());
            state.setString(2, newLibrarian.getName());
            state.setString(3, newLibrarian.getDepartment());

            state.executeUpdate();
            System.out.println("librarian added successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllLibrarians() {
        String sql = "select * from librarian";

        try (Connection con = DatabaseConnection.getDatabaseConnection();
             Statement state = con.createStatement();
             ResultSet rs = state.executeQuery(sql)) {
            System.out.printf("%-5s %-15s %-10s%n", "ID:", "Name", "Department");

            // Print a separator line
            System.out.printf("%-5s %-15s %-10s%n", "----", "---------------", "----------");



            while (rs.next()) {
                // Print data rows
                // %-5d means an integer, left-aligned, with a minimum width of 5 characters
                String id= rs.getString("userId");
                String name = rs.getString("name");
                String dept = rs.getString("department");
                System.out.printf("%-5s %-15s %-10s%n", id, name, dept);
//                System.out.println("[Librarian] ID: " + rs.getString("userId") +
//                        ", Name: " + rs.getString("name") +
//                        ", Department: " + rs.getString("department"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void updateLibrarian(String libId, String newName, String newDept) {
        String sql = "UPDATE librarian SET name = ? , department = ? WHERE userId = ?";

        try (Connection con = DatabaseConnection.getDatabaseConnection();
             PreparedStatement state = con.prepareStatement(sql)) {

            state.setString(1, newName);
            state.setString(2, newDept);
            state.setString(3, libId);

            state.executeUpdate();
            System.out.println("librarian updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void deleteLibrarian(String libId) {
        String sql = "DELETE FROM librarian WHERE userId = ?";

        try (Connection con = DatabaseConnection.getDatabaseConnection();
             PreparedStatement state = con.prepareStatement(sql)) {

            state.setString(1, libId);

            state.executeUpdate();
            System.out.println("librarian deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
}
