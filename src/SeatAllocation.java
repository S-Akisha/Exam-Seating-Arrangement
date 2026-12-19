
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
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
            JTextField roomNo = new JTextField(20);
            JTextField seatNo = new JTextField(20);
            JTextField examDate = new JTextField(20);

            JButton allocate = new JButton("Allocate");
            JButton update = new JButton("Update");
            JButton delete = new JButton("Delete");
            JButton view = new JButton("View");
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
            p4.add(new JLabel("Exam Name:"));
            p4.add(examName);

            JPanel p5 = new JPanel();
            p5.add(new JLabel("Room Number:"));
            p5.add(roomNo);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Seat Number:"));
            p6.add(seatNo);

            JPanel p7 = new JPanel();
            p7.add(new JLabel("Exam Date (YYYY-MM-DD):"));
            p7.add(examDate);

            JPanel p8 = new JPanel();
            p8.add(allocate);
            p8.add(update);
            p8.add(delete);
            p8.add(view);
            p8.add(reset);

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);
            frame.add(p8);

            // ALLOCATE SEAT
            allocate.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "INSERT INTO seat_allocation VALUES(?,?,?,?,?,?,?)";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(allocationID.getText()));
                    ps.setString(2, regNo.getText());
                    ps.setString(3, studentName.getText());
                    ps.setString(4, examName.getText());
                    ps.setString(5, roomNo.getText());
                    ps.setString(6, seatNo.getText());
                    ps.setDate(7, Date.valueOf(examDate.getText()));

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                        frame, "Seat Allocated Successfully");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // UPDATE ALLOCATION
            update.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "UPDATE seat_allocation SET register_no=?, student_name=?, exam_name=?, room_number=?, seat_number=?, exam_date=? WHERE allocation_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, regNo.getText());
                    ps.setString(2, studentName.getText());
                    ps.setString(3, examName.getText());
                    ps.setString(4, roomNo.getText());
                    ps.setString(5, seatNo.getText());
                    ps.setDate(6, Date.valueOf(examDate.getText()));
                    ps.setInt(7, Integer.parseInt(allocationID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Allocation Updated Successfully");
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Allocation ID Not Found");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // DELETE ALLOCATION
            delete.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "DELETE FROM seat_allocation WHERE allocation_id=?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(allocationID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Allocation Deleted Successfully");
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Allocation ID Not Found");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // VIEW ALL ALLOCATIONS IN A NEW WINDOW
            view.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "SELECT * FROM seat_allocation";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    DefaultTableModel model = new DefaultTableModel();

                    model.addColumn("Allocation ID");
                    model.addColumn("Register Number");
                    model.addColumn("Student Name");
                    model.addColumn("Exam Name");
                    model.addColumn("Room Number");
                    model.addColumn("Seat Number");
                    model.addColumn("Exam Date");

                    while (rs.next()) {
                        model.addRow(new Object[] {
                            rs.getInt("allocation_id"),
                            rs.getString("register_no"),
                            rs.getString("student_name"),
                            rs.getString("exam_name"),
                            rs.getString("room_number"),
                            rs.getString("seat_number"),
                            rs.getDate("exam_date")
                        });
                    }

                    if (model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(
                            frame, "No Seat Allocations Found");
                    } else {
                        JFrame viewFrame =
                            new JFrame("All Seat Allocation Details");

                        JTable table = new JTable(model);
                        JScrollPane scrollPane = new JScrollPane(table);

                        viewFrame.add(scrollPane);
                        viewFrame.setSize(900, 400);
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
                allocationID.setText("");
                regNo.setText("");
                studentName.setText("");
                examName.setText("");
                roomNo.setText("");
                seatNo.setText("");
                examDate.setText("");
            });

            frame.setSize(450, 500);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
