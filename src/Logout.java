import javax.swing.*;
import java.awt.*;

public class Logout {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Logout");
            frame.setLayout(new GridLayout(2,1,5,5));

            JLabel message = new JLabel(
                "Are you sure you want to Logout?",
                JLabel.CENTER);

            JButton yes = new JButton("Yes");
            JButton no = new JButton("No");

            JPanel p1 = new JPanel();
            p1.add(yes);
            p1.add(no);

            frame.add(message);
            frame.add(p1);

            yes.addActionListener(e -> {
                frame.dispose();
                Login.main(new String[]{});
            });

            no.addActionListener(e -> frame.dispose());

            frame.setSize(350,200);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}