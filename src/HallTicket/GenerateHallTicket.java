
package HallTicket;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class GenerateHallTicket {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Generate Hall Ticket");
            frame.setLayout(new GridLayout(10, 1, 5, 5));

            JTextField ticketID = new JTextField(20);
            JTextField regNo = new JTextField(20);
            JTextField studentName = new JTextField(20);

            JComboBox<String> department = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"});

            JTextField examName = new JTextField(20);
            JTextField examDate = new JTextField(20);

            JComboBox<String> session = new JComboBox<>(
                new String[]{"FN", "AN"});

            JTextField roomNumber = new JTextField(20);
            JTextField seatNumber = new JTextField(20);

            JButton generate = new JButton("Generate");
            JButton delete = new JButton("Delete");
            JButton view = new JButton("View");
            JButton reset = new JButton("Reset");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Ticket ID:"));
            p1.add(ticketID);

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
            p6.add(new JLabel("Exam Date (YYYY-MM-DD):"));
            p6.add(examDate);

            JPanel p7 = new JPanel();
            p7.add(new JLabel("Session:"));
            p7.add(session);

            JPanel p8 = new JPanel();
            p8.add(new JLabel("Room Number:"));
            p8.add(roomNumber);

            JPanel p9 = new JPanel();
            p9.add(new JLabel("Seat Number:"));
            p9.add(seatNumber);

            JPanel p10 = new JPanel();
            p10.add(generate);
            p10.add(delete);
            p10.add(view);
            p10.add(reset);

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);
            frame.add(p8);
            frame.add(p9);
            frame.add(p10);

            // GENERATE HALL TICKET
            generate.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    String sql =
                        "INSERT INTO hall_ticket VALUES(?,?,?,?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(ticketID.getText()));
                    ps.setString(2, regNo.getText());
                    ps.setString(3, studentName.getText());
                    ps.setString(4, department.getSelectedItem().toString());
                    ps.setString(5, examName.getText());
                    ps.setDate(6, Date.valueOf(examDate.getText()));
                    ps.setString(7, session.getSelectedItem().toString());
                    ps.setString(8, roomNumber.getText());
                    ps.setString(9, seatNumber.getText());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                        frame, "Hall Ticket Generated Successfully!");

                    ticketID.setText("");
                    regNo.setText("");
                    studentName.setText("");
                    examName.setText("");
                    examDate.setText("");
                    roomNumber.setText("");
                    seatNumber.setText("");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Error: " + ex.getMessage());
                }
            });

            // DELETE HALL TICKET USING TICKET ID
            delete.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    if (ticketID.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                            frame, "Please enter Ticket ID");
                        return;
                    }

                    String sql =
                        "DELETE FROM hall_ticket WHERE ticket_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(ticketID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Hall Ticket Deleted Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Ticket ID Not Found");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Error: " + ex.getMessage());
                }
            });

            // VIEW ALL HALL TICKETS
            view.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    String sql = "SELECT * FROM hall_ticket";

                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    DefaultTableModel model = new DefaultTableModel();

                    model.addColumn("Ticket ID");
                    model.addColumn("Register Number");
                    model.addColumn("Student Name");
                    model.addColumn("Department");
                    model.addColumn("Exam Name");
                    model.addColumn("Exam Date");
                    model.addColumn("Session");
                    model.addColumn("Room Number");
                    model.addColumn("Seat Number");

                    while (rs.next()) {

                        model.addRow(new Object[]{
                            rs.getInt("ticket_id"),
                            rs.getString("register_no"),
                            rs.getString("student_name"),
                            rs.getString("department"),
                            rs.getString("exam_name"),
                            rs.getDate("exam_date"),
                            rs.getString("session"),
                            rs.getString("room_number"),
                            rs.getString("seat_number")
                        });
                    }

                    if (model.getRowCount() == 0) {

                        JOptionPane.showMessageDialog(
                            frame, "No Hall Tickets Found");

                    } else {

                        JFrame viewFrame =
                            new JFrame("All Hall Ticket Details");

                        JTable table = new JTable(model);

                        JScrollPane scrollPane =
                            new JScrollPane(table);

                        viewFrame.add(scrollPane);
                        viewFrame.setSize(1100, 400);
                        viewFrame.setLocationRelativeTo(frame);
                        viewFrame.setDefaultCloseOperation(
                            JFrame.DISPOSE_ON_CLOSE);
                        viewFrame.setVisible(true);
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                        frame, "Error: " + ex.getMessage());
                }
            });

            // RESET
            reset.addActionListener(e -> {

                ticketID.setText("");
                regNo.setText("");
                studentName.setText("");
                examName.setText("");
                examDate.setText("");
                roomNumber.setText("");
                seatNumber.setText("");

                department.setSelectedIndex(0);
                session.setSelectedIndex(0);
            });

            frame.setSize(500, 600);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
