
package Admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class ViewStudent {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("View Student");
            frame.setLayout(new GridLayout(7, 1, 5, 5));

            JTextField studentID = new JTextField(20);
            JTextField regNo = new JTextField(20);
            JTextField name = new JTextField(20);
            JTextField department = new JTextField(20);
            JTextField year = new JTextField(20);
            JTextField section = new JTextField(20);

            studentID.setEditable(false);
            regNo.setEditable(false);
            name.setEditable(false);
            department.setEditable(false);
            year.setEditable(false);
            section.setEditable(false);

            JButton view = new JButton("View Student");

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
            p7.add(view);

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);

            view.addActionListener(e -> {

                try {
                    Connection con = DBConnection.getConnection();

                    if (con == null) {
                        JOptionPane.showMessageDialog(frame,
                            "Database Connection Failed!");
                        return;
                    }

                    String sql = "SELECT * FROM student";

                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(sql);

                    if (rs.next()) {
                        studentID.setText(String.valueOf(rs.getInt("student_id")));
                        regNo.setText(rs.getString("register_no"));
                        name.setText(rs.getString("student_name"));
                        department.setText(rs.getString("department"));
                        year.setText(rs.getString("year"));
                        section.setText(rs.getString("section"));
                    } else {
                        JOptionPane.showMessageDialog(frame,
                            "No Student Records Found");
                    }

                    rs.close();
                    st.close();
                    con.close();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                        ex.getMessage());
                }
            });

            frame.setSize(450, 450);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
