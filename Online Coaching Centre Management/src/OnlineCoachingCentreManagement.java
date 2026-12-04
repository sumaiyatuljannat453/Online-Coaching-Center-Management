import javax.swing.*;
import java.awt.*;

public class OnlineCoachingCentreManagement {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Online Coaching Centre Management");

        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        JLabel heading = new JLabel("ONLINE COACHING CENTRE");

        heading.setBounds(180, 30, 550, 50);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(35, 55, 90));

        frame.add(heading);
        JButton studentBtn = new JButton("Student Management");
        studentBtn.setBounds(300, 150, 280, 45);
        frame.add(studentBtn);

        JButton courseBtn = new JButton("Course Management");
        courseBtn.setBounds(300, 220, 280, 45);
        frame.add(courseBtn);

        JButton teacherBtn = new JButton("Teacher Management");
        teacherBtn.setBounds(300, 290, 280, 45);
        frame.add(teacherBtn);

        JButton paymentBtn = new JButton("Payment Management");
        paymentBtn.setBounds(300, 360, 280, 45);
        frame.add(paymentBtn);
        studentBtn.setFont(new Font("Arial", Font.BOLD, 15));
        courseBtn.setFont(new Font("Arial", Font.BOLD, 15));
        teacherBtn.setFont(new Font("Arial", Font.BOLD, 15));
        paymentBtn.setFont(new Font("Arial", Font.BOLD, 15));

        studentBtn.setBackground(new Color(45, 75, 120));
        courseBtn.setBackground(new Color(45, 75, 120));
        teacherBtn.setBackground(new Color(45, 75, 120));
        paymentBtn.setBackground(new Color(45, 75, 120));

        studentBtn.setForeground(Color.WHITE);
        courseBtn.setForeground(Color.WHITE);
        teacherBtn.setForeground(Color.WHITE);
        paymentBtn.setForeground(Color.WHITE);

        frame.setVisible(true);
    }
}
