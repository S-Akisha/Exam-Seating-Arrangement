
package Admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class AddRoom {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Add Room");
            frame.setLayout(new GridLayout(7, 1, 5, 5));

            JTextField roomID = new JTextField(20);
            JTextField roomNumber = new JTextField(20);
            JTextField building = new JTextField(20);
            JTextField floor = new JTextField(20);
            JTextField capacity = new JTextField(20);

            JComboBox<String> department = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"});

            JButton submit = new JButton("Submit");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Room ID:"));
            p1.add(roomID);

            JPanel p2 = new JPanel();
            p2.add(new JLabel("Room Number:"));
            p2.add(roomNumber);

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
            p6.add(department);

            JPanel p7 = new JPanel();
            p7.add(submit);

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);

            submit.addActionListener(e -> {

                try {
                    Connection con = DBConnection.getConnection();

                    if (con == null) {
                        JOptionPane.showMessageDialog(frame,
                            "Database Connection Failed!");
                        return;
                    }

                    String sql = "INSERT INTO room VALUES(?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(roomID.getText()));
                    ps.setString(2, roomNumber.getText());
                    ps.setString(3, building.getText());
                    ps.setInt(4, Integer.parseInt(floor.getText()));
                    ps.setInt(5, Integer.parseInt(capacity.getText()));
                    ps.setString(6, department.getSelectedItem().toString());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame,
                        "Room Added Successfully!");

                    ps.close();
                    con.close();

                    roomID.setText("");
                    roomNumber.setText("");
                    building.setText("");
                    floor.setText("");
                    capacity.setText("");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                        "Error: " + ex.getMessage());
                }
            });

            frame.setSize(450, 450);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
