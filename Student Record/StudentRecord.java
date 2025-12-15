import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

//PARENT CLASS (INHERITANCE BASE)
//Parent ng all classes
class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    //polymorphism method
    //Override sa child class student input
    public String getInfo() {
        return "Person: " + name;
    }
}
    
//CHILD CLASS (INHERITANCE at OVERRIDE)
class Student extends Person {
    private Long id;
    private Integer age;
    private String course;
    private String schoolYear;

    public Student(Long id, String name, Integer age, String course, String schoolYear) {
        super(name);
        this.id = id;
        this.age = age;
        this.course = course;
        this.schoolYear = schoolYear;
    }

    @Override
    public String getInfo() {
        return "\nID: " + id + "\nNAME: " + name + "\nAGE: " + age + "\nCOURSE: " + course + "\nSY: " + schoolYear;
    }

    public Long getId() {
        return id;
    }
    
    public Integer getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public String getYear() {
        return schoolYear;
    }
}

//GUI CLASS
public class StudentRecord extends JFrame {

    private JTextField idField, nameField, ageField, courseField, schoolYearField;
    private DefaultTableModel tableModel;

    //Polymorphism: ArrayList of Person storing Student objects
    private ArrayList<Person> studentList = new ArrayList<>();


    public StudentRecord() {
        setTitle("Student Record");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //INPUT PANEL
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 15, 15));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("NAME:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("AGE:"));
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("COURSE:"));
        courseField = new JTextField();
        inputPanel.add(courseField);

        inputPanel.add(new JLabel("SCHOOL-YEAR:"));
        schoolYearField = new JTextField();
        inputPanel.add(schoolYearField);

        add(inputPanel, BorderLayout.NORTH);

        //TABLE
        tableModel = new DefaultTableModel(new String[]{"ID", "NAME", "AGE", "COURSE", "SCHOOL-YEAR"}, 0);
        JTable table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        //BUTTON PANEL
        JPanel buttonPanel = new JPanel();

        JButton addBtn = new JButton("Add");
        JButton clearBtn = new JButton("Clear");
        JButton exitBtn = new JButton("Exit");

        buttonPanel.add(addBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(exitBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        //Button actions
        addBtn.addActionListener(e -> addStudent());
        clearBtn.addActionListener(e -> clearFields());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    //ADD STUDENT FUNCTION
    private void addStudent() {
        String name = nameField.getText().trim();

        String course = courseField.getText().trim();

        String schoolYear;
        try{
            schoolYear = schoolYearField.getText().trim();
        }catch(NumberFormatException e ) {
            JOptionPane.showMessageDialog(this, "Invalid ID format!");
            return;
        }

        if (name.isEmpty() || course.isEmpty() || schoolYear.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        Integer age;
        try{
            age = Integer.parseInt(ageField.getText().trim());
        }catch(NumberFormatException e ) {
            JOptionPane.showMessageDialog(this, "Invalid Age format!");
            return;
        }

        Long id;
        try{
            id = Long.parseLong(idField.getText().trim());
        }catch(NumberFormatException e ) {
            JOptionPane.showMessageDialog(this, "Invalid ID format!");
            return;
        }

        if (age == null || id == null) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        Person p = new Student(id, name, age, course, schoolYear);

        studentList.add(p);

        Student s = (Student) p; //cast para sa table display
        tableModel.addRow(new Object[]{s.getId(), s.name, s.getAge(), s.getCourse(), s.getYear()});

        clearFields();
        JOptionPane.showMessageDialog(this, "Student Added!");

        //Use overridden method getInfo()
        JOptionPane.showMessageDialog(this, "INFO:" + p.getInfo());
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        courseField.setText("");
        schoolYearField.setText("");
    }

    public static void main(String[] args) {
        StudentRecord app = new StudentRecord();
        ImageIcon image = new ImageIcon("images.png");
        app.setIconImage(image.getImage());
        app.setVisible(true);
    }
}
