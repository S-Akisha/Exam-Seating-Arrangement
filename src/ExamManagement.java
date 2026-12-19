
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class ExamManagement {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Exam Management");
            frame.setLayout(new GridLayout(9, 1, 5, 5));

            JTextField examID = new JTextField(20);
            JTextField examName = new JTextField(20);
            JTextField subjectCode = new JTextField(20);
            JTextField subjectName = new JTextField(20);
            JTextField date = new JTextField(20);

            JComboBox<String> dept = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"});

            JComboBox<String> year = new JComboBox<>(
                new String[]{"I", "II", "III", "IV"});

            JComboBox<String> session = new JComboBox<>(
                new String[]{"FN", "AN"});

            JButton add = new JButton("Add");
            JButton update = new JButton("Update");
            JButton delete = new JButton("Delete");
            JButton view = new JButton("View");
            JButton reset = new JButton("Reset");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Exam ID:"));
            p1.add(examID);

            JPanel p2 = new JPanel();
            p2.add(new JLabel("Exam Name:"));
            p2.add(examName);

            JPanel p3 = new JPanel();
            p3.add(new JLabel("Subject Code:"));
            p3.add(subjectCode);

            JPanel p4 = new JPanel();
            p4.add(new JLabel("Subject Name:"));
            p4.add(subjectName);

            JPanel p5 = new JPanel();
            p5.add(new JLabel("Department:"));
            p5.add(dept);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Year:"));
            p6.add(year);

            JPanel p7 = new JPanel();
            p7.add(new JLabel("Exam Date (YYYY-MM-DD):"));
            p7.add(date);

            JPanel p8 = new JPanel();
            p8.add(new JLabel("Session:"));
            p8.add(session);

            JPanel p9 = new JPanel();
            p9.add(add);
            p9.add(update);
            p9.add(delete);
            p9.add(view);
            p9.add(reset);

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);
            frame.add(p8);
            frame.add(p9);

            // ADD EXAM
            add.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "INSERT INTO exam VALUES(?,?,?,?,?,?,?,?)";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(examID.getText()));
                    ps.setString(2, examName.getText());
                    ps.setString(3, subjectCode.getText());
                    ps.setString(4, subjectName.getText());
                    ps.setString(5, dept.getSelectedItem().toString());
                    ps.setString(6, year.getSelectedItem().toString());
                    ps.setDate(7, Date.valueOf(date.getText()));
                    ps.setString(8, session.getSelectedItem().toString());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                        frame, "Exam Added Successfully");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // UPDATE EXAM
            update.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "UPDATE exam SET exam_name=?, subject_code=?, subject_name=?, department=?, year=?, exam_date=?, session=? WHERE exam_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, examName.getText());
                    ps.setString(2, subjectCode.getText());
                    ps.setString(3, subjectName.getText());
                    ps.setString(4, dept.getSelectedItem().toString());
                    ps.setString(5, year.getSelectedItem().toString());
                    ps.setDate(6, Date.valueOf(date.getText()));
                    ps.setString(7, session.getSelectedItem().toString());
                    ps.setInt(8, Integer.parseInt(examID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Exam Updated Successfully");
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Exam ID Not Found");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // DELETE EXAM
            delete.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "DELETE FROM exam WHERE exam_id=?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(examID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Exam Deleted Successfully");
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Exam ID Not Found");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // VIEW ALL EXAMS IN A NEW WINDOW
            view.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "SELECT * FROM exam";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    DefaultTableModel model = new DefaultTableModel();

                    model.addColumn("Exam ID");
                    model.addColumn("Exam Name");
                    model.addColumn("Subject Code");
                    model.addColumn("Subject Name");
                    model.addColumn("Department");
                    model.addColumn("Year");
                    model.addColumn("Exam Date");
                    model.addColumn("Session");

                    while (rs.next()) {
                        model.addRow(new Object[]{
                            rs.getInt("exam_id"),
                            rs.getString("exam_name"),
                            rs.getString("subject_code"),
                            rs.getString("subject_name"),
                            rs.getString("department"),
                            rs.getString("year"),
                            rs.getDate("exam_date"),
                            rs.getString("session")
                        });
                    }

                    if (model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(
                            frame, "No Exam Records Found");
                    } else {
                        JFrame viewFrame =
                            new JFrame("All Exam Details");

                        JTable table = new JTable(model);
                        JScrollPane scrollPane = new JScrollPane(table);

                        viewFrame.add(scrollPane);
                        viewFrame.setSize(1000, 400);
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
                examID.setText("");
                examName.setText("");
                subjectCode.setText("");
                subjectName.setText("");
                date.setText("");

                dept.setSelectedIndex(0);
                year.setSelectedIndex(0);
                session.setSelectedIndex(0);
            });

            frame.setSize(450, 550);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
