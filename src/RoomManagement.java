
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class RoomManagement {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Room Management");
            frame.setLayout(new GridLayout(7, 1, 5, 5));

            JTextField roomID = new JTextField(20);
            JTextField roomNo = new JTextField(20);
            JTextField building = new JTextField(20);
            JTextField floor = new JTextField(20);
            JTextField capacity = new JTextField(20);

            JComboBox<String> dept = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"});

            JButton add = new JButton("Add");
            JButton update = new JButton("Update");
            JButton delete = new JButton("Delete");
            JButton view = new JButton("View");
            JButton reset = new JButton("Reset");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Room ID:"));
            p1.add(roomID);

            JPanel p2 = new JPanel();
            p2.add(new JLabel("Room Number:"));
            p2.add(roomNo);

            JPanel p3 = new JPanel();
            p3.add(new JLabel("Building:"));
            p3.add(building);

            JPanel p4 = new JPanel();
            p4.add(new JLabel("Floor:"));
            p4.add(floor);

            JPanel p5 = new JPanel();
            p5.add(new JLabel("Capacity:"));
            p5.add(capacity);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Department:"));
            p6.add(dept);

            JPanel p7 = new JPanel();
            p7.add(add);
            p7.add(update);
            p7.add(delete);
            p7.add(view);
            p7.add(reset);

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);

            // ADD ROOM
            add.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "INSERT INTO room VALUES(?,?,?,?,?,?)";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(roomID.getText()));
                    ps.setString(2, roomNo.getText());
                    ps.setString(3, building.getText());
                    ps.setInt(4, Integer.parseInt(floor.getText()));
                    ps.setInt(5, Integer.parseInt(capacity.getText()));
                    ps.setString(6, dept.getSelectedItem().toString());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                        frame, "Room Added Successfully");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // UPDATE ROOM
            update.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "UPDATE room SET room_number=?, building=?, floor=?, capacity=?, department=? WHERE room_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, roomNo.getText());
                    ps.setString(2, building.getText());
                    ps.setInt(3, Integer.parseInt(floor.getText()));
                    ps.setInt(4, Integer.parseInt(capacity.getText()));
                    ps.setString(5, dept.getSelectedItem().toString());
                    ps.setInt(6, Integer.parseInt(roomID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Room Updated Successfully");
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Room ID Not Found");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // DELETE ROOM
            delete.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "DELETE FROM room WHERE room_id=?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(roomID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Room Deleted Successfully");
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Room ID Not Found");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // VIEW ALL ROOMS IN A NEW WINDOW
            view.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "SELECT * FROM room";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    DefaultTableModel model = new DefaultTableModel();

                    model.addColumn("Room ID");
                    model.addColumn("Room Number");
                    model.addColumn("Building");
                    model.addColumn("Floor");
                    model.addColumn("Capacity");
                    model.addColumn("Department");

                    while (rs.next()) {
                        model.addRow(new Object[]{
                            rs.getInt("room_id"),
                            rs.getString("room_number"),
                            rs.getString("building"),
                            rs.getInt("floor"),
                            rs.getInt("capacity"),
                            rs.getString("department")
                        });
                    }

                    if (model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(
                            frame, "No Room Records Found");
                    } else {
                        JFrame viewFrame =
                            new JFrame("All Room Details");

                        JTable table = new JTable(model);
                        JScrollPane scrollPane = new JScrollPane(table);

                        viewFrame.add(scrollPane);
                        viewFrame.setSize(800, 400);
                        viewFrame.setLocationRelativeTo(frame);
                        viewFrame.setDefaultCloseOperation(
                            JFrame.DISPOSE_ON_CLOSE);
                        viewFrame.setVisible(true);
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // RESET
            reset.addActionListener(e -> {
                roomID.setText("");
                roomNo.setText("");
                building.setText("");
                floor.setText("");
                capacity.setText("");
                dept.setSelectedIndex(0);
            });

            frame.setSize(450, 450);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
