package structures;

public class HashMapInt 
{
    private float number;
    private int numberOfAdditions = 1;

    // just a way of storing a number in a hashmap so that it can be incremented as well as added to
    // including finding it's 'average'
    public HashMapInt(float number)
    {
        this.number = number;
    }

    public void incrementNumber()
    {
        this.number += 1;
    }

    public void add(float newValue)
    {
        this.number += newValue;
        numberOfAdditions += 1;
    }

    public float getNumber()
    {
        return this.number;
    }

    public float getAverage()
    {
        return number / numberOfAdditions;
    }
}
