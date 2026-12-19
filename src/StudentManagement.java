
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import database.DBConnection;

public class StudentManagement {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Student Management");
            frame.setLayout(new GridLayout(9, 1, 5, 5));

            JTextField id = new JTextField(20);
            JTextField reg = new JTextField(20);
            JTextField name = new JTextField(20);

            JComboBox<String> dept = new JComboBox<>(
                new String[]{"AI&DS", "CSE", "ECE", "IT", "EEE"});

            JComboBox<String> year = new JComboBox<>(
                new String[]{"I", "II", "III", "IV"});

            JComboBox<String> section = new JComboBox<>(
                new String[]{"A", "B", "C", "D"});

            JButton add = new JButton("Add");
            JButton update = new JButton("Update");
            JButton delete = new JButton("Delete");
            JButton view = new JButton("View");
            JButton reset = new JButton("Reset");

            // STUDENT ID
            JPanel p1 = new JPanel();
            p1.add(new JLabel("Student ID:"));
            p1.add(id);

            // REGISTER NUMBER
            JPanel p2 = new JPanel();
            p2.add(new JLabel("Register Number:"));
            p2.add(reg);

            // STUDENT NAME
            JPanel p3 = new JPanel();
            p3.add(new JLabel("Student Name:"));
            p3.add(name);

            // DEPARTMENT
            JPanel p4 = new JPanel();
            p4.add(new JLabel("Department:"));
            p4.add(dept);

            // YEAR
            JPanel p5 = new JPanel();
            p5.add(new JLabel("Year:"));
            p5.add(year);

            // SECTION
            JPanel p6 = new JPanel();
            p6.add(new JLabel("Section:"));
            p6.add(section);

            // ADD AND UPDATE
            JPanel p7 = new JPanel();
            p7.add(add);
            p7.add(update);

            // DELETE, VIEW AND RESET
            JPanel p8 = new JPanel();
            p8.add(delete);
            p8.add(view);
            p8.add(reset);

            // ADD PANELS TO FRAME
            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);
            frame.add(p7);
            frame.add(p8);

            // ADD STUDENT
            add.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "INSERT INTO student VALUES(?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(id.getText()));
                    ps.setString(2, reg.getText());
                    ps.setString(3, name.getText());
                    ps.setString(4, dept.getSelectedItem().toString());
                    ps.setString(5, year.getSelectedItem().toString());
                    ps.setString(6, section.getSelectedItem().toString());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame,
                        "Student Added Successfully");

                }
                catch(Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // UPDATE STUDENT
            update.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "UPDATE student SET register_no=?, student_name=?, department=?, year=?, section=? WHERE student_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, reg.getText());
                    ps.setString(2, name.getText());
                    ps.setString(3, dept.getSelectedItem().toString());
                    ps.setString(4, year.getSelectedItem().toString());
                    ps.setString(5, section.getSelectedItem().toString());
                    ps.setInt(6, Integer.parseInt(id.getText()));

                    int result = ps.executeUpdate();

                    if(result > 0)
                        JOptionPane.showMessageDialog(frame,
                            "Student Updated Successfully");
                    else
                        JOptionPane.showMessageDialog(frame,
                            "Student ID Not Found");

                }
                catch(Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // DELETE STUDENT
            delete.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "DELETE FROM student WHERE student_id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(id.getText()));

                    int result = ps.executeUpdate();

                    if(result > 0)
                        JOptionPane.showMessageDialog(frame,
                            "Student Deleted Successfully");
                    else
                        JOptionPane.showMessageDialog(frame,
                            "Student ID Not Found");

                }
                catch(Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // VIEW ALL STUDENTS
            view.addActionListener(e -> {
                try (Connection con = DBConnection.getConnection()) {

                    String sql = "SELECT * FROM student";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery();

                    String[] columns = {
                        "Student ID",
                        "Register Number",
                        "Student Name",
                        "Department",
                        "Year",
                        "Section"
                    };

                    DefaultTableModel model =
                        new DefaultTableModel(columns, 0);

                    while(rs.next()) {

                        model.addRow(new Object[]{
                            rs.getInt("student_id"),
                            rs.getString("register_no"),
                            rs.getString("student_name"),
                            rs.getString("department"),
                            rs.getString("year"),
                            rs.getString("section")
                        });
                    }

                    JFrame viewFrame = new JFrame("All Student Details");

                    JTable table = new JTable(model);

                    JScrollPane scrollPane = new JScrollPane(table);

                    viewFrame.add(scrollPane);

                    viewFrame.setSize(800, 400);
                    viewFrame.setLocationRelativeTo(frame);
                    viewFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    viewFrame.setVisible(true);

                    if(model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(viewFrame,
                            "No Student Records Found");
                    }

                }
                catch(Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            // RESET
            reset.addActionListener(e -> {

                id.setText("");
                reg.setText("");
                name.setText("");

                dept.setSelectedIndex(0);
                year.setSelectedIndex(0);
                section.setSelectedIndex(0);

            });

            // FRAME SETTINGS
            frame.setSize(450, 500);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);

        });
    }
}
