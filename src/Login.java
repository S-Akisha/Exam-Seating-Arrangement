import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class Login {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Admin Login");
            frame.setLayout(new GridLayout(4, 1, 5, 5));

            JTextField username = new JTextField(20);
            JPasswordField password = new JPasswordField(20);

            JButton login = new JButton("Login");
            JButton reset = new JButton("Reset");

            JPanel p1 = new JPanel();
            p1.add(new JLabel("Username:"));
            p1.add(username);

            JPanel p2 = new JPanel();
            p2.add(new JLabel("Password:"));
            p2.add(password);

            JPanel p3 = new JPanel();
            p3.add(login);
            p3.add(reset);

            frame.add(new JLabel("ADMIN LOGIN", JLabel.CENTER));
            frame.add(p1);
            frame.add(p2);
            frame.add(p3);

            login.addActionListener(e -> {

                String user = username.getText();
                String pass = new String(password.getPassword());

                try (Connection con = DBConnection.getConnection()) {

                    String sql = "SELECT * FROM admin_login WHERE username=? AND password=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, user);
                    ps.setString(2, pass);

                    ResultSet rs = ps.executeQuery();

                    if(rs.next()) {

                        JOptionPane.showMessageDialog(frame,
                            "Login Successful");

                        frame.dispose();
                        Dashboard.main(new String[]{});

                    } else {

                        JOptionPane.showMessageDialog(frame,
                            "Invalid Username or Password");
                    }

                }
                catch(Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            });

            reset.addActionListener(e -> {
                username.setText("");
                password.setText("");
            });

            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}