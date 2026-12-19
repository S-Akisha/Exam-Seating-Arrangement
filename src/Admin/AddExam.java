
package Admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class AddExam {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Add Exam");
            frame.setLayout(new GridLayout(8, 1, 5, 5));

            JTextField examID = new JTextField(20);
            JTextField examName = new JTextField(20);
            JTextField subjectCode = new JTextField(20);
            JTextField subjectName = new JTextField(20);
            JTextField examDate = new JTextField(20);

            JComboBox<String> department = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"});

            JComboBox<String> year = new JComboBox<>(
                new String[]{"I", "II", "III", "IV"});

            JComboBox<String> session = new JComboBox<>(
                new String[]{"FN", "AN"});

            JButton submit = new JButton("Submit");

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
            p5.add(department);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Year:"));
            p6.add(year);

            JPanel p7 = new JPanel();
            p7.add(new JLabel("Exam Date (YYYY-MM-DD):"));
            p7.add(examDate);

            JPanel p8 = new JPanel();
            p8.add(new JLabel("Session:"));
            p8.add(session);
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

                    String sql = "INSERT INTO exam VALUES(?,?,?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(examID.getText()));
                    ps.setString(2, examName.getText());
                    ps.setString(3, subjectCode.getText());
                    ps.setString(4, subjectName.getText());
                    ps.setString(5, department.getSelectedItem().toString());
                    ps.setString(6, year.getSelectedItem().toString());
                    ps.setDate(7, Date.valueOf(examDate.getText()));
                    ps.setString(8, session.getSelectedItem().toString());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame,
                        "Exam Added Successfully!");

                    ps.close();
                    con.close();

                    examID.setText("");
                    examName.setText("");
                    subjectCode.setText("");
                    subjectName.setText("");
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
