import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;

public class OnlineCoachingCentreManagement {
    static ArrayList<String[]> students = new ArrayList<>();
    static ArrayList<String[]> courses = new ArrayList<>();
    static ArrayList<String[]> teachers = new ArrayList<>();
    static ArrayList<String[]> payments = new ArrayList<>();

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
            studentFrame.setSize(500, 480);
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
                }  else {
                String[] student = {name, id, phone, course};
                students.add(student);

                JOptionPane.showMessageDialog(studentFrame, "Student Registered Successfully!");

                nameField.setText("");
                idField.setText("");
                phoneField.setText("");
                courseField.setText("");
            }
            });
            JButton viewBtn = new JButton("View Students");
            viewBtn.setBounds(150, 330, 180, 35);
            studentFrame.add(viewBtn);

            viewBtn.addActionListener(action -> {
                StringBuilder list = new StringBuilder();

                for (String[] student : students) {
                    list.append("Name: ").append(student[0])
                            .append("\nID: ").append(student[1])
                            .append("\nPhone: ").append(student[2])
                            .append("\nCourse: ").append(student[3])
                            .append("\n----------------------\n");
                }

                if (students.isEmpty()) {
                    JOptionPane.showMessageDialog(studentFrame, "No students registered yet!");
                } else {
                    JOptionPane.showMessageDialog(studentFrame, list.toString());
                }
            });
            JButton deleteBtn = new JButton("Delete Student");
            deleteBtn.setBounds(150, 370, 180, 35);
            studentFrame.add(deleteBtn);

            deleteBtn.addActionListener(action -> {
                String studentId = JOptionPane.showInputDialog(studentFrame, "Enter Student ID:");

                if (studentId != null) {
                    boolean found = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i)[1].equals(studentId)) {
                            students.remove(i);
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        JOptionPane.showMessageDialog(studentFrame, "Student Deleted Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(studentFrame, "Student Not Found!");
                    }
                }
            });

            studentFrame.setVisible(true);
        });
        courseBtn.addActionListener(event -> {

            JFrame courseFrame = new JFrame("Course Management");
            courseFrame.setSize(500, 400);
            courseFrame.setLayout(null);
            courseFrame.setLocationRelativeTo(frame);

            JLabel title = new JLabel("Course Management");
            title.setBounds(130, 20, 250, 30);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            courseFrame.add(title);
            JLabel nameLabel = new JLabel("Course Name:");
            nameLabel.setBounds(50, 90, 120, 30);
            courseFrame.add(nameLabel);

            JTextField courseNameField = new JTextField();
            courseNameField.setBounds(180, 90, 200, 30);
            courseFrame.add(courseNameField);

            JLabel feeLabel = new JLabel("Course Fee:");
            feeLabel.setBounds(50, 150, 120, 30);
            courseFrame.add(feeLabel);

            JTextField feeField = new JTextField();
            feeField.setBounds(180, 150, 200, 30);
            courseFrame.add(feeField);
            JButton addBtn = new JButton("Add Course");
            addBtn.setBounds(150, 220, 180, 35);
            courseFrame.add(addBtn);

            addBtn.addActionListener(action -> {
                String name = courseNameField.getText();
                String fee = feeField.getText();

                if (name.isEmpty() || fee.isEmpty()) {
                    JOptionPane.showMessageDialog(courseFrame, "Please fill all fields!");
                } else {
                    String[] course = {name, fee};
                    courses.add(course);

                    JOptionPane.showMessageDialog(courseFrame, "Course Added Successfully!");

                    courseNameField.setText("");
                    feeField.setText("");
                }
            });
            JButton viewBtn = new JButton("View Courses");
            viewBtn.setBounds(150, 280, 180, 35);
            courseFrame.add(viewBtn);

            viewBtn.addActionListener(action -> {
                StringBuilder list = new StringBuilder();

                for (String[] course : courses) {
                    list.append("Course: ").append(course[0])
                            .append("\nFee: ").append(course[1])
                            .append("\n--------------------\n");
                }

                if (courses.isEmpty()) {
                    JOptionPane.showMessageDialog(courseFrame, "No courses available!");
                } else {
                    JOptionPane.showMessageDialog(courseFrame, list.toString());
                }
            });

            courseFrame.setVisible(true);
        });
        teacherBtn.addActionListener(event -> {

            JFrame teacherFrame = new JFrame("Teacher Management");
            teacherFrame.setSize(500, 450);
            teacherFrame.setLayout(null);
            teacherFrame.setLocationRelativeTo(frame);

            JLabel title = new JLabel("Teacher Management");
            title.setBounds(120, 20, 280, 30);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            teacherFrame.add(title);
            JLabel nameLabel = new JLabel("Teacher Name:");
            nameLabel.setBounds(50, 80, 120, 30);
            teacherFrame.add(nameLabel);

            JTextField teacherNameField = new JTextField();
            teacherNameField.setBounds(180, 80, 200, 30);
            teacherFrame.add(teacherNameField);

            JLabel idLabel = new JLabel("Teacher ID:");
            idLabel.setBounds(50, 130, 120, 30);
            teacherFrame.add(idLabel);

            JTextField teacherIdField = new JTextField();
            teacherIdField.setBounds(180, 130, 200, 30);
            teacherFrame.add(teacherIdField);

            JLabel phoneLabel = new JLabel("Phone Number:");
            phoneLabel.setBounds(50, 180, 120, 30);
            teacherFrame.add(phoneLabel);

            JTextField teacherPhoneField = new JTextField();
            teacherPhoneField.setBounds(180, 180, 200, 30);
            teacherFrame.add(teacherPhoneField);

            JLabel subjectLabel = new JLabel("Subject:");
            subjectLabel.setBounds(50, 230, 120, 30);
            teacherFrame.add(subjectLabel);

            JTextField subjectField = new JTextField();
            subjectField.setBounds(180, 230, 200, 30);
            teacherFrame.add(subjectField);
            JButton addTeacherBtn = new JButton("Add Teacher");
            addTeacherBtn.setBounds(150, 290, 180, 35);
            teacherFrame.add(addTeacherBtn);

            addTeacherBtn.addActionListener(action -> {

                String name = teacherNameField.getText();
                String id = teacherIdField.getText();
                String phone = teacherPhoneField.getText();
                String subject = subjectField.getText();

                if (name.isEmpty() || id.isEmpty() ||
                        phone.isEmpty() || subject.isEmpty()) {

                    JOptionPane.showMessageDialog(teacherFrame,
                            "Please fill all fields!");

                } else {

                    String[] teacher = {name, id, phone, subject};
                    teachers.add(teacher);

                    JOptionPane.showMessageDialog(teacherFrame,
                            "Teacher Added Successfully!");

                    teacherNameField.setText("");
                    teacherIdField.setText("");
                    teacherPhoneField.setText("");
                    subjectField.setText("");
                }
            });
            JButton viewTeacherBtn = new JButton("View Teachers");
            viewTeacherBtn.setBounds(150, 340, 180, 35);
            teacherFrame.add(viewTeacherBtn);

            viewTeacherBtn.addActionListener(action -> {

                StringBuilder list = new StringBuilder();

                for (String[] teacher : teachers) {

                    list.append("Name: ").append(teacher[0])
                            .append("\nID: ").append(teacher[1])
                            .append("\nPhone: ").append(teacher[2])
                            .append("\nSubject: ").append(teacher[3])
                            .append("\n----------------------\n");
                }

                if (teachers.isEmpty()) {
                    JOptionPane.showMessageDialog(teacherFrame,
                            "No teachers added yet!");
                } else {
                    JOptionPane.showMessageDialog(teacherFrame,
                            list.toString());
                }
            });

            teacherFrame.setVisible(true);
        });
        paymentBtn.addActionListener(event -> {

            JFrame paymentFrame = new JFrame("Payment Management");
            paymentFrame.setSize(500, 450);
            paymentFrame.setLayout(null);
            paymentFrame.setLocationRelativeTo(frame);

            JLabel title = new JLabel("Payment Management");
            title.setBounds(120, 20, 280, 30);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            paymentFrame.add(title);

            paymentFrame.setVisible(true);
            JLabel idLabel = new JLabel("Student ID:");
            idLabel.setBounds(50, 80, 120, 30);
            paymentFrame.add(idLabel);

            JTextField studentIdField = new JTextField();
            studentIdField.setBounds(180, 80, 200, 30);
            paymentFrame.add(studentIdField);

            JLabel nameLabel = new JLabel("Student Name:");
            nameLabel.setBounds(50, 130, 120, 30);
            paymentFrame.add(nameLabel);

            JTextField studentNameField = new JTextField();
            studentNameField.setBounds(180, 130, 200, 30);
            paymentFrame.add(studentNameField);

            JLabel courseLabel = new JLabel("Course Name:");
            courseLabel.setBounds(50, 180, 120, 30);
            paymentFrame.add(courseLabel);

            JTextField courseField = new JTextField();
            courseField.setBounds(180, 180, 200, 30);
            paymentFrame.add(courseField);

            JLabel amountLabel = new JLabel("Amount:");
            amountLabel.setBounds(50, 230, 120, 30);
            paymentFrame.add(amountLabel);

            JTextField amountField = new JTextField();
            amountField.setBounds(180, 230, 200, 30);
            paymentFrame.add(amountField);
            JButton submitBtn = new JButton("Submit Payment");
            submitBtn.setBounds(150, 290, 180, 35);
            paymentFrame.add(submitBtn);

            submitBtn.addActionListener(action -> {
                String id = studentIdField.getText();
                String name = studentNameField.getText();
                String course = courseField.getText();
                String amount = amountField.getText();

                if (id.isEmpty() || name.isEmpty() || course.isEmpty() || amount.isEmpty()) {
                    JOptionPane.showMessageDialog(paymentFrame, "Please fill all fields!");
                } else {
                    try {
                        double paymentAmount = Double.parseDouble(amount);

                        if (paymentAmount <= 0) {
                            JOptionPane.showMessageDialog(paymentFrame, "Enter a valid amount!");
                        } else {
                            String[] payment = {id, name, course, amount};
                            payments.add(payment);

                            JOptionPane.showMessageDialog(paymentFrame, "Payment Submitted Successfully!");

                            studentIdField.setText("");
                            studentNameField.setText("");
                            courseField.setText("");
                            amountField.setText("");
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(paymentFrame, "Enter a valid amount!");
                    }
                }
            });
            paymentFrame.setVisible(true);
        });
        frame.setVisible(true);

    }
}
