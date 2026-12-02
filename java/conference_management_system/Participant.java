package conference_management_system;

import java.util.Objects;

public class Participant {
    private String participantID;
    private String name;
    private int age;
    private String email;

    Participant(String participantID,String name,int age,String email){
        validateAge(age);
        validateEmail(email);
        validateID(participantID);
        validateName(name);
        this.participantID=participantID;
        this.name=name;
        this.age=age;
        this.email=email;
    }

    public String getparticipantID(){
        return this.participantID;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public String getEmail(){
        return this.email;
    }
    public void setparticipantID(String id){
        validateID(id);
        this.participantID=id;
    }
    public void setName(String name){
        validateName(name);
        this.name=name;
    }
    public void setAge(int age){
        validateAge(age);
        this.age=age;
    }
    public void setEmail(String email){
        validateEmail(email);
        this.email=email;
    }

    public boolean validateID(String id){
        if (id.length()==0 || id.isEmpty()){
            throw new IllegalArgumentException("Id cannot be null");
        }
        return true;
    }
    public boolean validateName(String name){
        if(name.length()<3){
            throw new IllegalArgumentException("name must be atleast 3 characters");
        }
        return true;
    }
    public boolean validateAge(int age){
        if(age<18 || age>100){
            throw new IllegalArgumentException("age must be between 18 and 100");
        }
        return true;
    }
    public boolean validateEmail(String email){
        if (email.contains("@")){
            return true;
        }
        throw new IllegalArgumentException("email must have @ symbol");
    }

    @Override 
    public String toString(){
        return "participant id : "+participantID+" name : "+name+" age : "+age+" email id : "+email;
    }

    @Override 
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }
        if (obj==null || getClass()!=obj.getClass()){
            return false;
        }
        Participant other=(Participant) obj;
        return this.participantID.equals(other.participantID);    

    }

   @Override
public int hashCode() {
    return Objects.hash(participantID);
}

}
