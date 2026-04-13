//imports necessary to run the GUI
import javax.swing.*;
import java.awt.*;
import java.sql.Array;
import java.util.ArrayList;

//This program creates a GUI with many options the perform specific actions through event handling
//Effectively taking the user option selected and gathering information or displaying information
public class GUI {
    //All of our wonderful arraylists and jlist + defaultlistmodel
    ArrayList<Student> studentList = new ArrayList<Student>();
    ArrayList<Course> courseList = new ArrayList<Course>();
    JList<String> studentJList;
    DefaultListModel<String> studentListModel;

    JFrame frame; // create a frame/text field object in the class so it can be used in a method outside the GUI constructor
    JLabel studentNamesLabel;
    int id;

    public GUI() {

        //dynamic list to list off students that exist onto the GUI
        studentListModel = new DefaultListModel<>();
        studentJList = new JList<>(studentListModel);

        //creates the frame and set dimensions
        frame = new JFrame("My first GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500,500);
        frame.setLayout(new BorderLayout());

        //creates the panel and sets position of the panels
        JPanel panel = new JPanel();
        JPanel studentPanel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        studentPanel.setLayout(new BoxLayout(studentPanel, BoxLayout.Y_AXIS));
        studentPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(10, 10, 10, 10), // top, left, bottom, right spacing
                        BorderFactory.createTitledBorder("Current Students")
                )
        );


        //Adds our panels to our GUI frame
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));

        mainPanel.add(panel);
        mainPanel.add(Box.createHorizontalStrut(50)); // spacing
        mainPanel.add(studentPanel);

        frame.add(mainPanel, BorderLayout.CENTER);

        // Creates our button objects
        JButton addStudentButton = new JButton("Add Student");
        JButton updateStudentButton = new JButton("Update Student");
        JButton viewStudentsButton = new JButton("View Students");
        JButton enrollStudentButton = new JButton("Enroll Student in a Course");
        JButton assignGradeButton = new JButton("Assign Grades to a Student");
        JButton addCourseButton = new JButton("Add a Course");
        studentNamesLabel = new JLabel("None");

        addStudentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        updateStudentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewStudentsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        enrollStudentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        assignGradeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addCourseButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Adds components to our panels with space in between each
        studentPanel.add(studentJList);
        studentPanel.setPreferredSize(new Dimension(150,0));
        panel.add(Box.createVerticalStrut(20));
        panel.add(addStudentButton);
        panel.add(Box.createVerticalStrut(20)); //makes space between the buttons
        panel.add(updateStudentButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(updateStudentButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(viewStudentsButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(enrollStudentButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(assignGradeButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(addCourseButton);

        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        studentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        // Add actions to buttons, in this case, the actions call methods for cleaner
        //readability of the GUI constructor
        addStudentButton.addActionListener(e -> {
            addStudent();
            updateStudentNameLabel();
        });
        updateStudentButton.addActionListener(e -> {
            updateStudent();
        });
        viewStudentsButton.addActionListener(e -> {
            viewStudents();
        });
        enrollStudentButton.addActionListener(e -> {
            enrollStudents();
        });
        addCourseButton.addActionListener(e -> {
            addCourse();
        });
        assignGradeButton.addActionListener(e -> {
            assignGrades();
        });

        // Make the frame visible
        frame.setVisible(true);
    }

    //Updates the student name label on the GUI
    public void updateStudentNameLabel(){
        studentListModel.clear();

        for(Student s : studentList){
            studentListModel.addElement(s.getName());
        }
    }

    //Assigns grades to students by selecting the student
    // then assigning the student a grade in each course they are enrolled in
    public void assignGrades() {
        if (studentList.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No students available.");
            return;
        }

        //build a dropdown of students
        String[] studentOptions = new String[studentList.size()];
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            studentOptions[i] = s.getName() + " ID: " + s.getID();
        }

        String selectedOption = (String) JOptionPane.showInputDialog(
                frame, "Select a student to assign grades to:", "Assign Grades",
                JOptionPane.PLAIN_MESSAGE, null, studentOptions, studentOptions[0]
        );

        if (selectedOption == null) return; // User canceled
        //gets the student Id
        int selectedId = Integer.parseInt(selectedOption.split(":")[1].trim());
        Student selectedStudent = null;
        for (Student s : studentList) {
            if (s.getID() == selectedId) {
                selectedStudent = s;
                break;
            }
        }
        if (selectedStudent == null) return;
        //sees if student is enrolled in courses
        if (selectedStudent.getEnrolledCourses().isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Student is not enrolled in any courses.");
            return;
        }
        //loops through each enrolled course, entering grades for each
        for (Course c : selectedStudent.getEnrolledCourses()) {
            boolean valid = false;
            while (!valid) {
                String input = JOptionPane.showInputDialog(
                        frame,
                        "Enter grade for " + selectedStudent.getName() + " in " + c.getCourseName() + ":"
                );

                if (input == null) {
                    JOptionPane.showMessageDialog(frame, "Grade cannot be null.");
                    continue;
                }
                input = input.trim(); //gets rid of any extra spacing
                if (input.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Grade cannot be blank.");
                    continue;
                }

                //validates the grade input
                try {
                    double grade = Double.parseDouble(input);
                    if (grade < 0 || grade > 100) {
                        JOptionPane.showMessageDialog(frame, "Grade must be between 0 and 100.");
                        continue;
                    }
                    selectedStudent.setGrades(c, input);
                    valid = true;
                    JOptionPane.showMessageDialog(frame,
                            selectedStudent.getName() + " assigned a " + grade + " in " + c.getCourseName());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(frame, "Invalid input. Enter a number.");
                }
            }
        }
    }

    //Creates courses for students to enroll in
    public void addCourse(){
        String courseName = JOptionPane.showInputDialog(frame, "Enter course name:");
        if(courseName == null || courseName.isBlank()){return;}

        int courseId = 0;
        boolean valid = false;
        //Input validation to ensure input is an integer
        while(!valid) {
            String newIdStr = JOptionPane.showInputDialog(frame, "Enter course ID:");
            if(newIdStr == null){return;}//user canceled, exit method
            else if(newIdStr.isBlank()){
                JOptionPane.showMessageDialog(frame, "Course ID cannot be empty, try again");
                continue;
            }
            if (newIdStr != null && !newIdStr.isEmpty()) {
                try {
                    courseId = Integer.parseInt(newIdStr);
                    if (courseId > 0) {
                        JOptionPane.showMessageDialog(frame, courseName + " has been added with the ID: " + courseId);
                        valid = true;
                    } else {
                        JOptionPane.showMessageDialog(frame, "Please enter valid input");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(frame, "Course ID must be an integer");
                }
            }
        }
        //adds the course to the list of existing courses
        Course newCourse = new Course(courseName, courseId);
        courseList.add(newCourse);
    }

    //Enrolls an existing student in a course
    public void enrollStudents(){
        if (studentList.isEmpty()){
            JOptionPane.showMessageDialog(frame, "No students to enroll. You must add students first.");
            return;
        }
        else if(courseList.isEmpty()){
            JOptionPane.showMessageDialog(frame, "No courses to enroll in. You must add courses first.");
            return;
        }
        //creates an array of course names
        String[] courseNames = new String[courseList.size()];
        for(int i = 0; i < courseList.size(); i++){
            courseNames[i] = courseList.get(i).getCourseName();
        }
        //Select a course from the list of courses
        String selectedCourse = (String) JOptionPane.showInputDialog(
                frame, "Select a course to enroll students in:", "Select Course",
                JOptionPane.PLAIN_MESSAGE,
                null, courseNames, courseNames[0]
        );
        if (selectedCourse == null) {return;}

        Course course = null;
        for(Course c : courseList){
            if(c.getCourseName().equals(selectedCourse)){
                course = c;
                break;
            }
        }
        //Select a student from the list of students
        String[] studentNames = new String[studentList.size()];
        for(int i = 0; i < studentList.size(); i++){
            studentNames[i] = studentList.get(i).getName();
        }
        //Lets the user pick a student
        String selectedName = (String) JOptionPane.showInputDialog(
                frame, "Select a student to enroll in " + course.getCourseName(), "Enroll Student",
                JOptionPane.PLAIN_MESSAGE,
                null, studentNames, studentNames[0]
        );
        if (selectedName == null) {return;}

        Student selectedStudent = null;
        for(Student s : studentList){
            if(s.getName().equals(selectedName)){
                selectedStudent = s;
                break;
            }
        }
        if(selectedStudent.getEnrolledCourses().contains(course)){
            JOptionPane.showMessageDialog(frame, selectedStudent.getName() + " is already enrolled in " + course.getCourseName());
            return;
        }
        //enroll the student in the course, updating the arraylists in each class appropriately
        selectedStudent.addCourse(course);
        course.addStudent(selectedStudent);

        JOptionPane.showMessageDialog(frame, selectedStudent.getName() + " has been enrolled in " + course.getCourseName());
    }

    //Prints details of each student, including name, id and courses they are enrolled in
    public void viewStudents(){
        if(studentList.isEmpty()){
            JOptionPane.showMessageDialog(frame, "No students available.");
            return;
        }

        //creates a list of students names and id's based on what students exist so far
        String[] studentOptions = new String[studentList.size()];
        for(int i = 0; i < studentList.size(); i++){
            Student s = studentList.get(i);
            studentOptions[i] = s.getName() + " ID: " + s.getID();
        }

        //creates a dropdown menu to select a student
        String selectedOption = (String) JOptionPane.showInputDialog(frame, "Select a student to view:",
                "View Student", JOptionPane.PLAIN_MESSAGE, null, studentOptions, studentOptions[0]);

        //Separates the selected students unique id
        String[] parts = selectedOption.split(":"); //Splits selectedOption to get the id for parsing
        int selectedId = Integer.parseInt(parts[1].trim()); //puts the student id into selectedId

        //creates a new temporary student to hold the selected student info
        Student selectedStudent = null;
        for(Student s : studentList){
            if(s.getID() == selectedId){
                selectedStudent = s;
                break;
            }
        }

        //prints the students information
        if(selectedStudent != null){
            ArrayList<Course> courses = selectedStudent.getEnrolledCourses();
            if(courses.isEmpty()){
                JOptionPane.showMessageDialog(frame, selectedStudent.getName() + " is not enrolled in any courses");
                return;
            }
            String coursesAndGrades = "";
            for(Course c : courses){
                String grade = selectedStudent.getGrade(c);
                if(grade == null){grade = "NA";}
                coursesAndGrades += c.getCourseName() + " -  Grade: " + grade + "\n";
            }
            JOptionPane.showMessageDialog(frame, "Name: " + selectedStudent.getName() + "\n ID: " +
                    selectedStudent.getID() + "\nEnrolled courses:\n" + coursesAndGrades);
        }
    }

    //Updates student information, including name and id
    public void updateStudent(){
        if (studentList.isEmpty()){
            JOptionPane.showMessageDialog(frame, "No students to update.");
            return;
        }
        //creates an array of student names
        String[] studentNames = new String[studentList.size()];
        for(int i = 0; i < studentList.size(); i++){
            studentNames[i] = studentList.get(i).getName();
        }
        //Lets the user pick a student
        String selectedName = (String) JOptionPane.showInputDialog(
                frame, "Select a student to update:", "Update student",
                JOptionPane.PLAIN_MESSAGE,
                null, studentNames, studentNames[0]
        );
        if (selectedName == null) {return;}

        Student selectedStudent = null;
        for(Student s : studentList){
            if(s.getName().equals(selectedName)){
                selectedStudent = s;
                break;
            }
        }

        //Input new student information with input validation
        if(selectedStudent != null){
            String newName = JOptionPane.showInputDialog(frame, "Enter new name: ", selectedStudent.getName());
            if(newName.isBlank()){
                JOptionPane.showMessageDialog(frame, "Name cannot be blank, try again");
                return;
            }
            if(newName != null && !newName.isEmpty()){
                selectedStudent.setName(newName);
            }
                boolean valid = false;
                //Input validation to ensure input is an integer
                while(!valid) {
                    String newIdStr = JOptionPane.showInputDialog(frame, "Enter new ID:", selectedStudent.getID());
                    if(newIdStr == null){return;}
                    else if(newIdStr.isBlank()){
                        JOptionPane.showMessageDialog(frame, "ID cannot be empty, try again");
                        continue;
                    }
                    if (newIdStr != null && !newIdStr.isEmpty()) {
                        try {
                            id = Integer.parseInt(newIdStr);
                            if (id > 0) {
                                //If input is valid, change the label text and display message
                                selectedStudent.setID(id);
                                valid = true;
                            } else {
                                JOptionPane.showMessageDialog(frame, "Please enter valid input");
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(frame, "ID must be an integer");
                        }
                    }
                }
            }

            JOptionPane.showMessageDialog(frame, "Student updated successfully!");
        updateStudentNameLabel();
        }


    public void addStudent(){
        //Changes the name label on our panel to the name inputted by the user, along with a message
        String studentName = JOptionPane.showInputDialog(frame, "What is the student's name?");
        while(studentName == null || studentName.isEmpty()){
            studentName = JOptionPane.showInputDialog(frame, "Cannot be blank, try again:");
            continue;
        }
        boolean valid = false;
        //Input validation to ensure input is an integer
        while(!valid) {
            String temp = JOptionPane.showInputDialog(frame, "What is the student's ID?");
            if(temp == null){return;}
            else if (temp.isBlank()){
                while(temp.isBlank()) {
                    temp = JOptionPane.showInputDialog(frame, "Cannot be blank, try again");
                    continue;
                }
            }
            try {
                id  = Integer.parseInt(temp);
                if (id > 0) {
                    //If input is valid, change the label text and display message
                    for(Student s : studentList){
                        if(s.getID() == id){
                            JOptionPane.showMessageDialog(frame, "A student already exists with this ID! Try another");
                            return;
                        }
                    }
                    valid = true;
                }
                else{
                    JOptionPane.showMessageDialog(frame, "Please enter valid input");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame,"ID must be an integer");
            }
        }
        Student s = new Student(studentName, id);
        studentList.add(s);

    }
}