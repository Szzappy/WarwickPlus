package structures;

import stores.CastCredit;
import stores.CrewCredit;
import stores.Person;

public class CreditsMetadata 
{
    CastCredit[] cast;
    CrewCredit[] crew;

    public CreditsMetadata(CastCredit[] cast, CrewCredit[] crew)
    {
        this.cast = cast;
        this.crew = crew;

        quickSortCast(cast, 0, cast.length - 1);
        quickSortCrew(crew, 0, crew.length - 1);
    }

    // getters
    public CastCredit[] getCast()
    {
        return this.cast;
    }

    public CrewCredit[] getCrew()
    {
        return this.crew;
    }

    // loops through the cast members and checks to see if their name contains a given string and if so it will add them to the arrayList
    public Person[] findCast(String valueToSearch)
    {
        ArrayList<Person> castList = new ArrayList<>(200);

        for (int i = 0; i < cast.length; i ++)
        {
            if (cast[i].getName().contains(valueToSearch))
            {
                castList.add(new Person(cast[i].getID(), cast[i].getName(), cast[i].getProfilePath()));
            }
        }
        return castList.getPersonArrayFromArrayList(castList.getNumberOfElements());
    }

    // a quick sort for the cast members
    public void quickSortCast(CastCredit arrayToSort[], int left, int right) 
    {
        if (left < right) 
        {
            int pivot = sortIterationCast(arrayToSort, left, right);
    
            quickSortCast(arrayToSort, left, pivot - 1);
            quickSortCast(arrayToSort, pivot + 1, right);
        }
    }

    int sortIterationCast(CastCredit arrayToSort[], int left, int right) 
    {
        int pivot = arrayToSort[right].getOrder();
        int counter = (left - 1);
    
        for (int i = left; i < right; i++) 
        {
            if (arrayToSort[i].getOrder() <= pivot) 
            {
                counter += 1;
                CastCredit temp = arrayToSort[counter];

                arrayToSort[counter] = arrayToSort[i];
                arrayToSort[i] = temp;
            }
        }

        int returnValue = counter + 1;
        CastCredit temp = arrayToSort[returnValue];

        arrayToSort[returnValue] = arrayToSort[right];
        arrayToSort[right] = temp;

        return returnValue;
    }

    // a quick sort for the crew, cannot compare two different conditions with one sort so they mst be duplicated
    public void quickSortCrew(CrewCredit arrayToSort[], int left, int right) 
    {
        // if this condition is met, continue the recursion
        if (left < right) 
        {
            int pivot = sortIterationCrew(arrayToSort, left, right);
    
            // calling quick sorts on both parts of the array
            quickSortCrew(arrayToSort, left, pivot - 1);
            quickSortCrew(arrayToSort, pivot + 1, right);
        }
    }

    int sortIterationCrew(CrewCredit arrayToSort[], int left, int right) 
    {
        int pivot = arrayToSort[right].getID();
        int counter = (left - 1);
    
        for (int i = left; i < right; i++) 
        {
            if (arrayToSort[i].getID() <= pivot) 
            {
                counter += 1;
                CrewCredit temp = arrayToSort[counter];

                arrayToSort[counter] = arrayToSort[i];
                arrayToSort[i] = temp;
            }
        }

        int returnValue = counter + 1;
        CrewCredit temp = arrayToSort[returnValue];

        arrayToSort[returnValue] = arrayToSort[right];
        arrayToSort[right] = temp;

        return returnValue;
    }
}
