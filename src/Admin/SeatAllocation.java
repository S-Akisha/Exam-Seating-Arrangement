
package Admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class SeatAllocation {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Seat Allocation");
            frame.setLayout(new GridLayout(8, 1, 5, 5));

            JTextField allocationID = new JTextField(20);
            JTextField regNo = new JTextField(20);
            JTextField studentName = new JTextField(20);
            JTextField examName = new JTextField(20);
            JTextField roomNumber = new JTextField(20);
            JTextField seatNumber = new JTextField(20);
            JTextField examDate = new JTextField(20);

            JButton submit = new JButton("Allocate Seat");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Allocation ID:"));
            p1.add(allocationID);

            JPanel p2 = new JPanel();
            p2.add(new JLabel("Register Number:"));
            p2.add(regNo);

            JPanel p3 = new JPanel();
            p3.add(new JLabel("Student Name:"));
            p3.add(studentName);

            JPanel p4 = new JPanel();
            p4.add(new JLabel("Exam Name:"));
            p4.add(examName);

            JPanel p5 = new JPanel();
            p5.add(new JLabel("Room Number:"));
            p5.add(roomNumber);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Seat Number:"));
            p6.add(seatNumber);

            JPanel p7 = new JPanel();
            p7.add(new JLabel("Exam Date (YYYY-MM-DD):"));
            p7.add(examDate);

            JPanel p8 = new JPanel();
            p8.add(submit);

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);
            frame.add(p8);

            submit.addActionListener(e -> {

                try {
                    Connection con = DBConnection.getConnection();

                    if (con == null) {
                        JOptionPane.showMessageDialog(frame,
                            "Database Connection Failed!");
                        return;
                    }

                    String sql = "INSERT INTO seat_allocation VALUES(?,?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(allocationID.getText()));
                    ps.setString(2, regNo.getText());
                    ps.setString(3, studentName.getText());
                    ps.setString(4, examName.getText());
                    ps.setString(5, roomNumber.getText());
                    ps.setString(6, seatNumber.getText());
                    ps.setDate(7, Date.valueOf(examDate.getText()));

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame,
                        "Seat Allocated Successfully!");

                    ps.close();
                    con.close();

                    allocationID.setText("");
                    regNo.setText("");
                    studentName.setText("");
                    examName.setText("");
                    roomNumber.setText("");
                    seatNumber.setText("");
                    examDate.setText("");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                        "Error: " + ex.getMessage());
                }
            });

            frame.setSize(450, 500);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
