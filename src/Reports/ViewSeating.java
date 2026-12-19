
package Reports;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class ViewSeating {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("View Seating");
            frame.setLayout(new GridLayout(9, 1, 5, 5));

            JTextField allocationID = new JTextField(15);
            JTextField regNo = new JTextField(15);
            JTextField studentName = new JTextField(15);
            JTextField examName = new JTextField(15);
            JTextField roomNo = new JTextField(15);
            JTextField seatNo = new JTextField(15);

            JComboBox<String> department = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"}
            );

            JButton view = new JButton("View");
            JButton delete = new JButton("Delete");
            JButton reset = new JButton("Reset");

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
            p4.add(new JLabel("Department:"));
            p4.add(department);

            JPanel p5 = new JPanel();
            p5.add(new JLabel("Exam Name:"));
            p5.add(examName);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Room Number:"));
            p6.add(roomNo);

            JPanel p7 = new JPanel();
            p7.add(new JLabel("Seat Number:"));
            p7.add(seatNo);

            JPanel p8 = new JPanel();
            p8.add(view);
            p8.add(delete);
            p8.add(reset);

            frame.add(new JLabel("VIEW SEATING DETAILS", JLabel.CENTER));
            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);
            frame.add(p8);

            // VIEW ALL SEATING DETAILS
            view.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    String sql =
                        "SELECT s.allocation_id, s.register_no, " +
                        "s.student_name, s.exam_name, s.room_number, " +
                        "s.seat_number, st.department " +
                        "FROM seat_allocation s " +
                        "LEFT JOIN student st " +
                        "ON s.register_no = st.register_no";

                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    DefaultTableModel model = new DefaultTableModel();

                    model.addColumn("Allocation ID");
                    model.addColumn("Register Number");
                    model.addColumn("Student Name");
                    model.addColumn("Department");
                    model.addColumn("Exam Name");
                    model.addColumn("Room Number");
                    model.addColumn("Seat Number");

                    while (rs.next()) {

                        model.addRow(new Object[]{
                            rs.getInt("allocation_id"),
                            rs.getString("register_no"),
                            rs.getString("student_name"),
                            rs.getString("department"),
                            rs.getString("exam_name"),
                            rs.getString("room_number"),
                            rs.getString("seat_number")
                        });
                    }

                    if (model.getRowCount() == 0) {

                        JOptionPane.showMessageDialog(
                            frame, "No Seating Records Found"
                        );

                    } else {

                        JFrame viewFrame =
                            new JFrame("All Seating Details");

                        JTable table = new JTable(model);

                        JScrollPane scrollPane =
                            new JScrollPane(table);

                        viewFrame.add(scrollPane);
                        viewFrame.setSize(1000, 400);
                        viewFrame.setLocationRelativeTo(frame);
                        viewFrame.setDefaultCloseOperation(
                            JFrame.DISPOSE_ON_CLOSE
                        );
                        viewFrame.setVisible(true);
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                        frame, "Error: " + ex.getMessage()
                    );
                }
            });

            // DELETE SEATING RECORD USING ALLOCATION ID
            delete.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    if (allocationID.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                            frame, "Please Enter Allocation ID"
                        );
                        return;
                    }

                    String sql =
                        "DELETE FROM seat_allocation WHERE allocation_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(allocationID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Seating Record Deleted Successfully!"
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Allocation ID Not Found"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                        frame, "Error: " + ex.getMessage()
                    );
                }
            });

            // RESET
            reset.addActionListener(e -> {

                allocationID.setText("");
                regNo.setText("");
                studentName.setText("");
                examName.setText("");
                roomNo.setText("");
                seatNo.setText("");

                department.setSelectedIndex(0);
            });

            frame.setSize(450, 550);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);

        });
    }
}
