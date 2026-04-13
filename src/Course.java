import java.util.ArrayList;

public class Course {
    String courseName;
    int courseId;
    ArrayList<Student> studentList = new ArrayList<Student>();

    public Course(String name, int id){
        this.courseName = name;
        this.courseId = id;
    }

    //getters
    public String getCourseName(){return courseName;}
    public int getCourseId(){return courseId;}

    public ArrayList<Student> getStudentList(){
        return studentList;
    }

    public void addStudent(Student student){
        studentList.add(student);
    }


}
