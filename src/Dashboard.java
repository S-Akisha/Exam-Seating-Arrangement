import javax.swing.*;
import java.awt.*;

public class Dashboard
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("EXAM SEATING ARRANGEMENT & HALL TICKET GENERATOR");
            frame.setLayout(new GridLayout(7,1,5,5));

            JButton student = new JButton("Student Management");
            JButton exam = new JButton("Exam Management");
            JButton room = new JButton("Room Management");
            JButton seat = new JButton("Seat Allocation");
            JButton report = new JButton("Reports");
            JButton logout = new JButton("Logout");

            JPanel p1 = new JPanel();
            p1.add(student);

            JPanel p2 = new JPanel();
            p2.add(exam);

            JPanel p3 = new JPanel();
            p3.add(room);

            JPanel p4 = new JPanel();
            p4.add(seat);

            JPanel p5 = new JPanel();
            p5.add(report);

            JPanel p6 = new JPanel();
            p6.add(logout);

            frame.add(new JLabel("ADMIN DASHBOARD", JLabel.CENTER));

            frame.add(p1);
            frame.add(p2);
            frame.add(p3);
            frame.add(p4);
            frame.add(p5);
            frame.add(p6);

            student.addActionListener(e ->
                StudentManagement.main(new String[]{})
            );

            exam.addActionListener(e ->
                ExamManagement.main(new String[]{})
            );

            room.addActionListener(e ->
                RoomManagement.main(new String[]{})
            );

            seat.addActionListener(e ->
                SeatAllocation.main(new String[]{})
            );

            report.addActionListener(e -> {

                JFrame reportFrame = new JFrame("Reports");
                reportFrame.setLayout(new GridLayout(3,1,5,5));

                JButton examReport = new JButton("Exam Report");
                JButton viewSeating = new JButton("View Seating");

                JPanel rp1 = new JPanel();
                rp1.add(examReport);

                JPanel rp2 = new JPanel();
                rp2.add(viewSeating);

                reportFrame.add(new JLabel("REPORT MANAGEMENT", JLabel.CENTER));
                reportFrame.add(rp1);
                reportFrame.add(rp2);

                examReport.addActionListener(a ->
                    Reports.ExamReport.main(new String[]{})
                );

                viewSeating.addActionListener(a ->
                    Reports.ViewSeating.main(new String[]{})
                );

                reportFrame.setSize(400,250);
                reportFrame.setLocationRelativeTo(null);
                reportFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                reportFrame.setVisible(true);

            });

            logout.addActionListener(e -> {
                int choice = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to Logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
                );

                if(choice == JOptionPane.YES_OPTION)
                {
                    frame.dispose();
                    Login.main(new String[]{});
                }
            });

            frame.setSize(450,600);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

        });
    }
}