package cinema_booking_system;
import java.util.Objects;
public class Movie {
    private int movieID;
    private String title;
    private Genre genre;
    private double ticketPrice;
    private int availableSeats;
    
    public Movie(int movieID,String title,Genre genre,double ticketPrice,int availableSeats){
        this.movieID=movieID;
        this.title=title;
        this.genre=genre;
        this.ticketPrice=ticketPrice;
        this.availableSeats=availableSeats;
    }

    public int getMovieID() {
        return movieID;
    }

    public void setMovieID(int movieID) {
        this.movieID = movieID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public String toString() {
        return "Movie [movieID=" + movieID + ", title=" + title + ", genre=" + genre + ", ticketPrice=" + ticketPrice
                + ", availableSeats=" + availableSeats + "]";
    }

    
    @Override 
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }

        if(obj==null || obj.getClass()!=this.getClass()){
            return false;
        }

        Movie other=(Movie) obj;
        return this.movieID == other.movieID;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(movieID);
    }



}
