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
        studentBtn.addActionListener(event -> {

            JFrame studentFrame = new JFrame("Student Registration");
            studentFrame.setSize(500, 400);
            studentFrame.setLayout(null);
            studentFrame.setLocationRelativeTo(frame);

            JLabel title = new JLabel("Student Registration");
            title.setBounds(130, 20, 250, 30);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            studentFrame.add(title);
            JLabel nameLabel = new JLabel("Student Name:");
            nameLabel.setBounds(50, 80, 120, 30);
            studentFrame.add(nameLabel);

            JTextField nameField = new JTextField();
            nameField.setBounds(180, 80, 200, 30);
            studentFrame.add(nameField);

            JLabel idLabel = new JLabel("Student ID:");
            idLabel.setBounds(50, 130, 120, 30);
            studentFrame.add(idLabel);

            JTextField idField = new JTextField();
            idField.setBounds(180, 130, 200, 30);
            studentFrame.add(idField);

            JLabel phoneLabel = new JLabel("Phone Number:");
            phoneLabel.setBounds(50, 180, 120, 30);
            studentFrame.add(phoneLabel);

            JTextField phoneField = new JTextField();
            phoneField.setBounds(180, 180, 200, 30);
            studentFrame.add(phoneField);

            JLabel courseLabel = new JLabel("Course Name:");
            courseLabel.setBounds(50, 230, 120, 30);
            studentFrame.add(courseLabel);

            JTextField courseField = new JTextField();
            courseField.setBounds(180, 230, 200, 30);
            studentFrame.add(courseField);
            JButton registerBtn = new JButton("Register Student");
            registerBtn.setBounds(150, 290, 180, 35);
            studentFrame.add(registerBtn);

            registerBtn.addActionListener(action -> {
                String name = nameField.getText();
                String id = idField.getText();
                String phone = phoneField.getText();
                String course = courseField.getText();

                if (name.isEmpty() || id.isEmpty() || phone.isEmpty() || course.isEmpty()) {
                    JOptionPane.showMessageDialog(studentFrame, "Please fill all fields!");
                } else {
                    JOptionPane.showMessageDialog(studentFrame, "Student Registered Successfully!");
                }
            });

            studentFrame.setVisible(true);
        });

        frame.setVisible(true);
    }
}
