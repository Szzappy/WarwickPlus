package structures;

import java.time.LocalDateTime;

public class Review 
{
    private int userid;
    private int movieid;
    float rating;
    LocalDateTime timestamp;

    // constructor
    public Review(int userid, int movieid, float rating, LocalDateTime timestamp)
    {
        this.userid = userid;
        this.movieid = movieid;
        this.rating = rating;
        this.timestamp = timestamp;
    }

    // getters
    public int getUserID()
    {
        return this.userid;
    }

    public int getMovieID()
    {
        return this.movieid;
    }

    public float getRating()
    {
        return this.rating;
    }

    public LocalDateTime getTimestamp()
    {
        return this.timestamp;
    }

    // used in the set method to make this value into a new one, essentially a new constructor
    public void Reset(int userid, int movieid, float rating, LocalDateTime timestamp)
    {
        this.userid = userid;
        this.movieid = movieid;
        this.rating = rating;
        this.timestamp = timestamp;
    }
}
