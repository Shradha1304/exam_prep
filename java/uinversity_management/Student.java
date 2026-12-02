package uinversity_management;

public class Student {
    private String studentID;
    private String name;
    private int age;
    private double GPA;

    public Student(String studentID,String name,int age,double GPA){
        validateStudentID(studentID);
        ValidateAge(age);
        ValidateGPA(GPA);
        ValidateName(name);
        this.studentID=studentID;
        this.name=name;
        this.age=age;
        this.GPA=GPA;
    }

    public String getStudentID(){
        return this.studentID;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public double getGPA(){
        return this.GPA;
    }

    public void setStudenID(String studentID){
        validateStudentID(studentID);
        this.studentID=studentID;
    }
    public void setName(String name){
        ValidateName(name);
        this.name=name;
    }
    public void setAge(int age){
        ValidateAge(age);
        this.age=age;
    }
    public void setGPA(double GPA){
        ValidateGPA(GPA);
        this.GPA=GPA;
    }

    public boolean validateStudentID(String studentID){
        if (studentID.length()==0 || studentID.isEmpty()){
            throw new IllegalArgumentException("Student id cannot be null");
        }
        return true;
    }

    public boolean ValidateName(String name){
        if(name.length()<3){
            throw new IllegalArgumentException("Name must be atleast 3 characters");
        }
        return true;
    }

    public boolean ValidateAge(int age){
        if(age<16 || age>100){
            throw new IllegalArgumentException("Age should be between 16 and 100");
        }
        return true;
    }
    public boolean ValidateGPA(double GPA){
        if (GPA<0.0 || GPA>4.0){
            throw new IllegalArgumentException("GPA must be between 0.0 to 4.0");
        }
        return true;
    }
    
}
