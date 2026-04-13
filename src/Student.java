import java.util.ArrayList;
import java.util.HashMap;

public class Student {
    private String name;
    private int id;
    private ArrayList<Course> enrolledCourses = new ArrayList<Course>();
    private HashMap<Course, String> grades;

    public Student(String name, int id){
        this.name = name;
        this.id = id;
        this.grades = new HashMap<>();
    }

    //setters
    public void setID(int id){this.id = id;}
    public void setName(String name){this.name = name;}
    public void setGrades(Course c, String grade){
        grades.put(c, grade);
    }

    //getters
    public String getName(){return name;}
    public int getID(){return id;}
    public ArrayList<Course> getEnrolledCourses(){
        return enrolledCourses;
    }
    public String getGrade(Course c){
        return grades.get(c);
    }

    public void addCourse(Course c){
        enrolledCourses.add(c);
    }
}
