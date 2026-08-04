import java.sql.*;

public class Operations {

    public void addItem(Item item) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO items(name, price, quantity) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, item.name);
            ps.setDouble(2, item.price);
            ps.setInt(3, item.quantity);

            ps.executeUpdate();
            System.out.println("Item Added");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewItems() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM items");

            while (rs.next()) {
            System.out.println("\nID and Name and Price and Quantity");

                System.out.println(rs.getInt("id"));
                System.out.println(rs.getString("name"));
                System.out.println(rs.getDouble("price"));
                System.out.println(rs.getInt("quantity"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public Item getItemById(int id) {
        Item item = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM items WHERE id=?");

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                item = new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
        return item;
    }

    public void updateItem(int id, int qty) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("UPDATE items SET quantity=? WHERE id=?");

            ps.setInt(1, qty);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Item Updated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteItem(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM items WHERE id=?");

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Item Deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
