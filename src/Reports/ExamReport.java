
package Reports;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class ExamReport {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Exam Report");
            frame.setLayout(new GridLayout(9, 1, 5, 5));

            JTextField reportID = new JTextField(15);
            JTextField examID = new JTextField(15);
            JTextField examName = new JTextField(15);
            JTextField subjectCode = new JTextField(15);
            JTextField examDate = new JTextField(15);

            JComboBox<String> department = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"}
            );

            JComboBox<String> year = new JComboBox<>(
                new String[]{"I", "II", "III", "IV"}
            );

            JButton generate = new JButton("Generate");
            JButton delete = new JButton("Delete");
            JButton view = new JButton("View");
            JButton reset = new JButton("Reset");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Report ID:"));
            p1.add(reportID);

            JPanel p2 = new JPanel();
            p2.add(new JLabel("Exam ID:"));
            p2.add(examID);

            JPanel p3 = new JPanel();
            p3.add(new JLabel("Exam Name:"));
            p3.add(examName);

            JPanel p4 = new JPanel();
            p4.add(new JLabel("Subject Code:"));
            p4.add(subjectCode);

            JPanel p5 = new JPanel();
            p5.add(new JLabel("Department:"));
            p5.add(department);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Year:"));
            p6.add(year);

            JPanel p7 = new JPanel();
            p7.add(new JLabel("Exam Date (YYYY-MM-DD):"));
            p7.add(examDate);

            JPanel p8 = new JPanel();
            p8.add(generate);
            p8.add(delete);
            p8.add(view);
            p8.add(reset);

            frame.add(new JLabel("EXAM REPORT", JLabel.CENTER));
            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);
            frame.add(p8);

            // GENERATE EXAM REPORT
            generate.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    String sql = "INSERT INTO exam_report VALUES(?,?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(reportID.getText()));
                    ps.setInt(2, Integer.parseInt(examID.getText()));
                    ps.setString(3, examName.getText());
                    ps.setString(4, subjectCode.getText());
                    ps.setString(5, department.getSelectedItem().toString());
                    ps.setString(6, year.getSelectedItem().toString());
                    ps.setDate(7, Date.valueOf(examDate.getText()));

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                        frame, "Exam Report Generated Successfully"
                    );

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Error: " + ex.getMessage()
                    );
                }
            });

            // DELETE EXAM REPORT USING REPORT ID
            delete.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    if (reportID.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                            frame, "Please Enter Report ID"
                        );
                        return;
                    }

                    String sql =
                        "DELETE FROM exam_report WHERE report_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(reportID.getText()));

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Exam Report Deleted Successfully"
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Report ID Not Found"
                        );
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Error: " + ex.getMessage()
                    );
                }
            });

            // VIEW ALL EXAM REPORTS
            view.addActionListener(e -> {

                try (Connection con = DBConnection.getConnection()) {

                    String sql = "SELECT * FROM exam_report";

                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    DefaultTableModel model = new DefaultTableModel();

                    model.addColumn("Report ID");
                    model.addColumn("Exam ID");
                    model.addColumn("Exam Name");
                    model.addColumn("Subject Code");
                    model.addColumn("Department");
                    model.addColumn("Year");
                    model.addColumn("Exam Date");

                    while (rs.next()) {

                        model.addRow(new Object[]{
                            rs.getInt("report_id"),
                            rs.getInt("exam_id"),
                            rs.getString("exam_name"),
                            rs.getString("subject_code"),
                            rs.getString("department"),
                            rs.getString("year"),
                            rs.getDate("exam_date")
                        });
                    }

                    if (model.getRowCount() == 0) {

                        JOptionPane.showMessageDialog(
                            frame, "No Exam Reports Found"
                        );

                    } else {

                        JFrame viewFrame =
                            new JFrame("All Exam Reports");

                        JTable table = new JTable(model);

                        JScrollPane scrollPane =
                            new JScrollPane(table);

                        viewFrame.add(scrollPane);
                        viewFrame.setSize(950, 400);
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

            // RESET
            reset.addActionListener(e -> {

                reportID.setText("");
                examID.setText("");
                examName.setText("");
                subjectCode.setText("");
                examDate.setText("");

                department.setSelectedIndex(0);
                year.setSelectedIndex(0);
            });

            frame.setSize(500, 550);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);

        });
    }
}
