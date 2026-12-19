
package Admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class AddStudent
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Add Student");
            frame.setLayout(new GridLayout(7, 1, 5, 5));

            JTextField studentID = new JTextField(20);
            JTextField regNo = new JTextField(20);
            JTextField name = new JTextField(20);

            JComboBox<String> department = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"});

            JComboBox<String> year = new JComboBox<>(
                new String[]{"I", "II", "III", "IV"});

            JComboBox<String> section = new JComboBox<>(
                new String[]{"A", "B", "C", "D"});

            JButton submit = new JButton("Submit");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Student ID:"));
            p1.add(studentID);

            JPanel p2 = new JPanel();
            p2.add(new JLabel("Register Number:"));
            p2.add(regNo);

            JPanel p3 = new JPanel();
            p3.add(new JLabel("Student Name:"));
            p3.add(name);

            JPanel p4 = new JPanel();
            p4.add(new JLabel("Department:"));
            p4.add(department);

            JPanel p5 = new JPanel();
            p5.add(new JLabel("Year:"));
            p5.add(year);

            JPanel p6 = new JPanel();
            p6.add(new JLabel("Section:"));
            p6.add(section);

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

                if(studentID.getText().isEmpty() ||
                   regNo.getText().isEmpty() ||
                   name.getText().isEmpty())
                {
                    JOptionPane.showMessageDialog(frame,
                        "Please fill all the details");
                    return;
                }

                try
                {
                    Connection con = DBConnection.getConnection();

                    if(con == null)
                    {
                        JOptionPane.showMessageDialog(frame,
                            "Database Connection Failed!");
                        return;
                    }

                    String sql = "INSERT INTO student VALUES(?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(studentID.getText()));
                    ps.setString(2, regNo.getText());
                    ps.setString(3, name.getText());
                    ps.setString(4, department.getSelectedItem().toString());
                    ps.setString(5, year.getSelectedItem().toString());
                    ps.setString(6, section.getSelectedItem().toString());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame,
                        "Student Added Successfully!");

                    ps.close();
                    con.close();

                    studentID.setText("");
                    regNo.setText("");
                    name.setText("");

                }
                catch(Exception ex)
                {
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
