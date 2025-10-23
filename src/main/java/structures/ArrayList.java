package structures;

import stores.Company;
import stores.Person;

public class ArrayList<E>
{
    private Object[] elements;
    private int size;
    private int currentIndex;

    // constructor for arraylist
    public ArrayList(int size)
    {
        // current index can be used for the current size of the array
        this.currentIndex = 0;

        // this is the overall size of the array including empty spaces
        this.size = size;

        // this is the array that stores the values
        elements = new Object[size];
    }

    // adds an element to the arrayList
    public void add(E elementToInsert)
    {
        // if the array is full then we need to make a new one, the size is increased
        // by the current array's size / 2 so we increase the size by 1.5x
        if (this.currentIndex >= size)
        {
            this.size += (this.size / 2);

            Object[] newArray = new Object[this.size];

            // copying all of the values to teh bigger array
            for (int i = 0; i < this.currentIndex; i++) 
            {
                newArray[i] = this.elements[i];
            } 

            this.elements = newArray;
        }

        // adding the value to the array
        this.elements[currentIndex] = elementToInsert;
        this.currentIndex += 1;
    }

    // removes a value from the arrayList O(n)
    public boolean remove(Object itemToRemove)
    {
        int indexFound = -1;

        // finding the value to remove, if it isn't found then the index will stay as -1
        for (int i = 0; i < this.currentIndex; i ++)
        {
            if (this.elements[i] == itemToRemove)
            {
                indexFound = i;
                break;
            }
        }

        if (indexFound == -1)
            return false;

        // shifting all of the values back one to remove the empty space in the array
        for (int i = indexFound; i < this.currentIndex; i ++)
        {
            this.elements[i] = this.elements[i + 1];
        }

        this.currentIndex -= 1;

        return true;
    }

    // removes a value at an index O(n)
    public boolean removeIndex(int index)
    {
        for (int i = index; i < this.currentIndex; i ++)
        {
            this.elements[i] = this.elements[i + 1];
        }

        this.currentIndex -= 1;

        return true;
    }

    // gets a value at an index
    public Object get(int index)
    {
        if (index > currentIndex)
            return null;
            
        return this.elements[index];
    }

    // sets a value at an index
    public void set(int index, Object newValue)
    {
        this.elements[index] = newValue;
    }

    // returns the number of items in the array
    public int getNumberOfElements()
    {
        return this.currentIndex;
    }

    // converts our arrayList to an integer array
    public int[] getIntArrayFromArrayList(int limit)
    {
        int[] returnValue = new int[getNumberOfElements()];

        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (int) elements[i];
        }

        return returnValue;
    }

    public float[] getFloatArrayFromArrayList(int limit)
    {
        float[] returnValue = new float[getNumberOfElements()];

        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (float) elements[i];
        }

        return returnValue;
    }

    public String[] getStringArrayFromArrayList(int limit)
    {
        String[] returnValue = new String[getNumberOfElements()];

        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (String) elements[i];
        }

        return returnValue;
    }

    public Person[] getPersonArrayFromArrayList(int limit)
    {
        Person[] returnValue = new Person[getNumberOfElements()];

        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (Person) elements[i];
        }

        return returnValue;
    }

    public Company[] getCompanyArrayFromArrayList(int limit)
    {
        Company[] returnValue = new Company[getNumberOfElements()];

        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (Company) elements[i];
        }

        return returnValue;
    }
}