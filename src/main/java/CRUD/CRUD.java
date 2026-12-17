
package CRUD;
import java.sql.*;

public class CRUD {

    Connection connection;

    public CRUD(Connection conn) {
        this.connection = conn;
    }

    public void getAllEmployees() {
        String query = "select * from employee";

        try {

            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            UI.Elements.table(rs);

        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }

    public boolean addEmployee(String name, int age, String designation, int exp) {

        String query = "insert into employee (name, age, designation, experience) values (?, ?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, designation);
            ps.setInt(4, exp);

            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteById(int id) {

        String query = "delete from employee where id=?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("THERE WAS AN ERROR!");
            return false;
        }
    }

    public void searchById(int id) {
        String query = "select * from employee where id = " + Integer.toString(id);

        try {

            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            UI.Elements.table(rs);

        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }
}
