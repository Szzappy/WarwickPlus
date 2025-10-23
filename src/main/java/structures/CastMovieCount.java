package structures;

import stores.Person;

public class CastMovieCount 
{
    // this is essentially a way of storing an actor with the variable person as well as the number of
    // movies that they have been in.
    private int movieCount = 0;
    private Person person;

    public CastMovieCount(Person person)
    {
        this.person = person;
    }

    // adds 1 to the movie count
    public void incrementMovieCount()
    {
        movieCount += 1;
    }

    // getters
    public int getMovieCount()
    {
        return movieCount;
    }

    public Person getPerson()
    {
        return this.person;
    }
}
