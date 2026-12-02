package conference_management_system;
import java.util.HashSet;
import java.util.Set;

public class Session {
    private  SessionType sessionType;
    private String sessionID;
    private String title;
    private int capacity;
    private Set<Participant> participants;

    Session(SessionType sessionType,String sessionID,String title,int capacity ){

    setSessionID(sessionID);
    setTitle(title);
    setSessionType(sessionType);
    setCapacity(capacity);
        participants=new HashSet<>();
    }
    public String getSessionID(){
        return this.sessionID;
    }
    public String getTitle(){
        return this.title;
    }
    public int getCapacity(){
        return this.capacity;
    }
    public SessionType getSessionType(){
        return this.sessionType;
    }
    public Set<Participant> getParticipants(){
        return new HashSet<>(participants);
    }

    public void setSessionID(String sessionID){
        if(sessionID==null || sessionID.isEmpty()){
            throw new IllegalArgumentException("session id cannot be null");
        }
        this.sessionID=sessionID;
    }
    public void setTitle(String title){
        if(title==null || title.length()<3){
            throw new IllegalArgumentException("title should be atleast 3 characters");
        }
        this.title=title;
    }
    public void setCapacity(int capacity){
        if(capacity<0){
            throw new IllegalArgumentException("capacity cannot be zero");
        }
        this.capacity=capacity;
    }
    public void setSessionType(SessionType sessionType){
        if (sessionType==null){
            throw new IllegalArgumentException("session type cannot be empty");
        }
        this.sessionType=sessionType;
    }

    public boolean addParticipant(Participant p){
        if (p==null){
            throw new IllegalArgumentException("Participants cannot be empty");
        }
        if (participants.contains(p) || participants.size()>capacity){
            return false;
        }
        return participants.add(p);

    }

    public boolean removeParticipant(Participant p){
        return participants.remove(p);
    }

    public int getParticipantCount(){
        return participants.size();
    }

    @Override 
    public boolean equals(Object obj){
        if( this==obj){
            return false;
        }
        if(obj==null || getClass()!=obj.getClass()){
            return false;
        }
        Session other=(Session) obj;
        return sessionID.equals(other.sessionID);
    }

    @Override 
    public int hashCode(){
        return sessionID.hashCode();
    }
    @Override 
    public String toString(){
            return "Session ID: " + sessionID +
           ", Title: " + title +
           ", Type: " + sessionType +
           ", Capacity: " + capacity +
           ", Participants: " + participants.size();
    }

}                                               
