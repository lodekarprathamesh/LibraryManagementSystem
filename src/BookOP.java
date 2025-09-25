
import java.sql.*;

public class BookOP {

    public void addBook(Book newBook){
        String sql = "INSERT INTO books (id,title,author) VALUES (?,?,?)";
        try (Connection con = DatabaseConnection.getDatabaseConnection();
             PreparedStatement state = con.prepareStatement(sql)){

            state.setString(1,newBook.getId());
            state.setString(2,newBook.getTitle());
            state.setString(3,newBook.getAuthor());

            state.executeUpdate();
            System.out.println("Book Added Successfully");

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void getAllBooks(){
        String sql = "SELECT * FROM books";

        try(Connection conn = DatabaseConnection.getDatabaseConnection();
            Statement state = conn.createStatement();
            ResultSet rs = state.executeQuery(sql)){

            System.out.printf("%-5s %-40s %-10s%n", "ID:", "Title", "Author");

            // Print a separator line
            System.out.printf("%-5s %-40s %-10s%n", "----", "---------------", "----------");

            while(rs.next()){
                String id= rs.getString("id");
                String name = rs.getString("title");
                String author = rs.getString("author");
                System.out.printf("%-5s %-40s %-10s%n", id, name, author);

//                System.out.println("[Book] ID: " + rs.getString("id") +
//                        ", Title: " + rs.getString("title") +
//                        ", Author: " + rs.getString("author"));
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }

    public void updateBook(String id ,String newTitle,String newAuthor){
        String sql = "UPDATE books SET title = ? , author = ? WHERE id=?";
        try (Connection con = DatabaseConnection.getDatabaseConnection();
             PreparedStatement state = con.prepareStatement(sql)){

            state.setString(1,newTitle);
            state.setString(2,newAuthor);
            state.setString(3,id);

            state.executeUpdate();
            System.out.println("Book Updated Successfully");

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteBook(String id){
        String sql = "DELETE FROM books WHERE id = ?";
        try(Connection con = DatabaseConnection.getDatabaseConnection();
            PreparedStatement state = con.prepareStatement(sql)){

            state.setString(1,id);
            state.executeUpdate();
            System.out.println("Book deleted successfully");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

}
