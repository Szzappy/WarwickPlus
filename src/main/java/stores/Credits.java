package stores;

import structures.*;

import interfaces.ICredits;

public class Credits implements ICredits{
    Stores stores;

    // use to store all of the movies that have credits assigned to them
    ArrayList creditsKeys;

    // used to store all of the movies that have credits assigned
    HashMap creditsTable;

    /**
     * The constructor for the Credits data store. This is where you should
     * initialise your data structures.
     * 
     * @param stores An object storing all the different key stores, 
     *               including itself
     */
    public Credits (Stores stores) {
        this.stores = stores;
        this.creditsKeys = new ArrayList<Integer>(200);
        this.creditsTable = new HashMap<>(1381);
    }

    /**
     * Adds data about the people who worked on a given film. The movie ID should be
     * unique
     * 
     * @param cast An array of all cast members that starred in the given film
     * @param crew An array of all crew members that worked on a given film
     * @param id   The (unique) movie ID
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean add(CastCredit[] cast, CrewCredit[] crew, int id) 
    {
        // checking if there already exists a set of credits for a film
        for (int i = 0; i < creditsKeys.getNumberOfElements(); i ++)
        {
            if (id == (int) creditsKeys.get(i))
            {
                return false;
            }
        }

        // adding the key and values to the hashmap and arraylist
        creditsKeys.add(id);
        creditsTable.add(id, new CreditsMetadata(cast, crew));

        return true;
    }

    /**
     * Remove a given films data from the data structure
     * 
     * @param id The movie ID
     * @return TRUE if the data was removed, FALSE otherwise
     */
    @Override
    public boolean remove(int id) 
    {
        // checking if there is a value to remove
        if (creditsTable.get(id) == null)
        {
            return false;
        }

        // if there is then remove it
        creditsKeys.remove(id);
        return creditsTable.removeV(id);
    }

    /**
     * Gets all the cast members for a given film
     * 
     * @param filmID The movie ID
     * @return An array of CastCredit objects, one for each member of cast that is 
     *         in the given film. The cast members should be in "order" order. If
     *         there is no cast members attached to a film, or the film canot be 
     *         found, then return an empty array
     */
    @Override
    public CastCredit[] getFilmCast(int filmID) 
    {
        CastCredit[] returnValue = {};

        // checking to see if there are no movies or the movie has no credits
        if (creditsKeys.getNumberOfElements() == 0 || creditsTable.get(filmID) == null)
        {
            return returnValue;
        }

        return ((CreditsMetadata)creditsTable.get(filmID)).getCast();
    }

    /**
     * Gets all the crew members for a given film
     * 
     * @param filmID The movie ID
     * @return An array of CrewCredit objects, one for each member of crew that is
     *         in the given film. The crew members should be in ID order. If there 
     *         is no crew members attached to a film, or the film canot be found, 
     *         then return an empty array
     */
    @Override
    public CrewCredit[] getFilmCrew(int filmID) 
    {
        CrewCredit[] returnValue = {};

        // checking to see if there are no movies or the movie has no credits
        if (creditsKeys.getNumberOfElements() == 0 || creditsTable.get(filmID) == null)
        {
            return returnValue;
        }

        return ((CreditsMetadata)creditsTable.get(filmID)).getCrew();
    }

    /**
     * Gets the number of cast that worked on a given film
     * 
     * @param filmID The movie ID
     * @return The number of cast member that worked on a given film. If the film
     *         cannot be found, then return -1
     */
    @Override
    public int sizeOfCast(int filmID) 
    {
        // check if film exists
        if (creditsTable.get(filmID) == null)
        {
            return -1;
        }

        return ((CreditsMetadata)creditsTable.get(filmID)).getCast().length;
    }

    /**
     * Gets the number of crew that worked on a given film
     * 
     * @param filmID The movie ID
     * @return The number of crew member that worked on a given film. If the film
     *         cannot be found, then return -1
     */
    @Override
    public int sizeofCrew(int filmID) 
    {
        // check if film exists
        if (creditsTable.get(filmID) == null)
        {
            return -1;
        }

        return ((CreditsMetadata)creditsTable.get(filmID)).getCrew().length;
    }

    /**
     * Gets the number of films stored in this data structure
     * 
     * @return The number of films in the data structure
     */
    @Override
    public int size() 
    {
        return creditsKeys.getNumberOfElements();
    }

    /**
     * Gets a list of all unique cast members present in the data structure
     * 
     * @return An array of all unique cast members as Person objects. If there are 
     *         no cast members, then return an empty array
     */
    @Override
    public Person[] getUniqueCast() 
    {
        return getUnique(2);
    }

    /**
     * Gets a list of all unique crew members present in the data structure
     * 
     * @return An array of all unique crew members as Person objects. If there are
     *         no crew members, then return an empty array
     */
    @Override
    public Person[] getUniqueCrew() 
    {
        return getUnique(1);
    }


    // this function is used for both the crew and the cast so combining it into one makes sense
    private Person[] getUnique(int type)
    {
        // if there are no movie credits
        if (creditsKeys.getNumberOfElements() == 0)
        {
            return new Person[0];
        }

        ArrayList<Person> uniquePeople = new ArrayList<>(100);
        HashMap currentlyAddedPeople = new HashMap<>(12161);

        for (int i = 0; i < creditsKeys.getNumberOfElements(); i ++)
        {
            CrewCredit[] currentCrew = (CrewCredit[])((CreditsMetadata) creditsTable.get((int)creditsKeys.get(i))).getCrew();
            CastCredit[] currentCast = (CastCredit[])((CreditsMetadata) creditsTable.get((int)creditsKeys.get(i))).getCast();

            if (type == 1) // checking if we are using the crew or the cast
            {
                for (int j = 0; j < currentCrew.length; j ++)
                {
                    // if the crew member is not present in the hashmap, then it is unique
                    if (currentlyAddedPeople.get(currentCrew[j].getID()) == null)
                    {
                        uniquePeople.add(new Person(currentCrew[j].getID(), currentCrew[j].getName(), currentCrew[j].getProfilePath()));
                        currentlyAddedPeople.add(currentCrew[j].getID(), 1);
                    }
                }
            }
            else
            {
                for (int j = 0; j < currentCast.length; j ++)
                {
                    // if the cast member is not present in the hashmap, then it is unique
                    // using the hashmap find function because it is O(1)
                    if (currentlyAddedPeople.get(currentCast[j].getID()) == null)
                    {
                        uniquePeople.add(new Person(currentCast[j].getID(), currentCast[j].getName(), currentCast[j].getProfilePath()));
                        currentlyAddedPeople.add(currentCast[j].getID(), 1);
                    }
                }
            }
        }

        return uniquePeople.getPersonArrayFromArrayList(uniquePeople.getNumberOfElements());
    }

    /**
     * Get all the cast members that have the given string within their name
     * 
     * @param cast The string that needs to be found
     * @return An array of unique Person objects of all cast members that have the 
     *         requested string in their name
     */
    @Override
    public Person[] findCast(String cast) 
    { 
        if (creditsKeys.getNumberOfElements() == 0)
        {
            return null;
        }

        ArrayList<Person> validCast = new ArrayList<>(100);

        Person[] uniquePeople = getUniqueCast();

        // loop through the cast members and see if they fulfil the criteria
        for (int i = 0; i < uniquePeople.length; i ++)
        {
            if (uniquePeople[i].getName().contains(cast))
            {
                validCast.add(uniquePeople[i]);
            }
        }

        return validCast.getPersonArrayFromArrayList(validCast.getNumberOfElements());
    }

    /**
     * Get all the crew members that have the given string within their name
     * 
     * @param crew The string that needs to be found
     * @return An array of unique Person objects of all crew members that have the 
     *         requested string in their name
     */
    @Override
    public Person[] findCrew(String crew) 
    {
        // does the same thing as the cast 
        if (creditsKeys.getNumberOfElements() == 0)
        {
            return null;
        }

        ArrayList<Person> validCrew = new ArrayList<>(100);

        Person[] uniquePeople = getUniqueCrew();

        for (int i = 0; i < uniquePeople.length; i ++)
        {
            if (uniquePeople[i].getName().contains(crew))
            {
                validCrew.add(uniquePeople[i]);
            }
        }
        return validCrew.getPersonArrayFromArrayList(validCrew.getNumberOfElements());
    }

    /**
     * Gets the Person object corresponding to the cast ID
     * 
     * @param castID The cast ID of the person to be found
     * @return The Person object corresponding to the cast ID provided. 
     *         If a person cannot be found, then return null
     */
    @Override
    public Person getCast(int castID) 
    {
        Person[] uniquePeople = getUniqueCast();

        // looping through the unique cast to find the correct person via linear search
        for (int i = 0; i < uniquePeople.length; i ++)
        {
            if (uniquePeople[i].getID() == castID)
            {
                return uniquePeople[i];
            }
        } 

        return null;
    }

    /**
     * Gets the Person object corresponding to the crew ID
     * 
     * @param crewID The crew ID of the person to be found
     * @return The Person object corresponding to the crew ID provided. 
     *         If a person cannot be found, then return null
     */
    @Override
    public Person getCrew(int crewID)
    {
        Person[] uniquePeople = getUniqueCrew();

        // same thing as for the cast however this time with the crew
        for (int i = 0; i < uniquePeople.length; i ++)
        {
            if (uniquePeople[i].getID() == crewID)
            {
                return uniquePeople[i];
            }
        } 

        return null;
    }

    
    /**
     * Get an array of film IDs where the cast member has starred in
     * 
     * @param castID The cast ID of the person
     * @return An array of all the films the member of cast has starred
     *         in. If there are no films attached to the cast member, 
     *         then return an empty array
     */
    @Override
    public int[] getCastFilms(int castID)
    {
        ArrayList<Integer> films = new ArrayList<>(100);

        // looping through all of the credits
        for (int i = 0; i < creditsKeys.getNumberOfElements(); i ++)
        {
            CastCredit[] currentCast = (CastCredit[])((CreditsMetadata) creditsTable.get((int)creditsKeys.get(i))).getCast();

            // finding a cast and then looping through its members to see if that member was in the film
            for (int j = 0; j < currentCast.length; j ++)
            {
                if (currentCast[j].getID() == castID)
                {
                    films.add((int)creditsKeys.get(i));
                }
            }
        }

        if (films.getNumberOfElements() == 0)
        {
            return new int[0];
        }

        return films.getIntArrayFromArrayList(films.getNumberOfElements());
    }

    /**
     * Get an array of film IDs where the crew member has starred in
     * 
     * @param crewID The crew ID of the person
     * @return An array of all the films the member of crew has starred
     *         in. If there are no films attached to the crew member, 
     *         then return an empty array
     */
    @Override
    public int[] getCrewFilms(int crewID) 
    {
        ArrayList<Integer> films = new ArrayList<>(100);

        for (int i = 0; i < creditsKeys.getNumberOfElements(); i ++)
        {
            CrewCredit[] currentCrew = (CrewCredit[])((CreditsMetadata) creditsTable.get((int)creditsKeys.get(i))).getCrew();

            for (int j = 0; j < currentCrew.length; j ++)
            {
                if (currentCrew[j].getID() == crewID)
                {
                    films.add((int)creditsKeys.get(i));
                }
            }
        }

        if (films.getNumberOfElements() == 0)
        {
            return new int[0];
        }

        return films.getIntArrayFromArrayList(films.getNumberOfElements());
    }

    /**
     * Get the films that this cast member stars in (in the top 3 cast
     * members/top 3 billing). This is determined by the order field in
     * the CastCredit class
     * 
     * @param castID The cast ID of the cast member to be searched for
     * @return An array of film IDs where the the cast member stars in.
     *         If there are no films where the cast member has starred in,
     *         or the cast member does not exist, return an empty array
     */
    @Override
    public int[] getCastStarsInFilms(int castID)
    {
        ArrayList<Integer> films = new ArrayList<>(100);

        for (int i = 0; i < creditsKeys.getNumberOfElements(); i ++)
        {
            CastCredit[] currentCast = (CastCredit[])((CreditsMetadata) creditsTable.get((int)creditsKeys.get(i))).getCast();

            // if the cast member's order is less than 3 then they starred in the film and thus that film should be added
            for (int j = 0; j < currentCast.length; j ++)
            {
                if (currentCast[j].getID() == castID && currentCast[j].getOrder()  < 3)
                {
                    films.add((int)creditsKeys.get(i));
                }
            }
        }

        if (films.getNumberOfElements() == 0)
        {
            return new int[0];
        }

        return films.getIntArrayFromArrayList(films.getNumberOfElements());
    }
    
    /**
     * Get Person objects for cast members who have appeared in the most
     * films. If the cast member has multiple roles within the film, then
     * they would get a credit per role played. For example, if a cast
     * member performed as 2 roles in the same film, then this would count
     * as 2 credits. The list should be ordered by the highest number of credits.
     * 
     * @param numResults The maximum number of elements that should be returned
     * @return An array of Person objects corresponding to the cast members
     *         with the most credits, ordered by the highest number of credits.
     *         If there are less cast members that the number required, then the
     *         list should be the same number of cast members found.
     */
    @SuppressWarnings("unchecked")
    @Override
    public Person[] getMostCastCredits(int numResults) 
    {
        HashMap allCast = new HashMap<>(15473);
        ArrayList<Integer> castIds = new ArrayList<>(5000);

        // if there are no credits, then return the empty array
        if (creditsKeys.getNumberOfElements() == 0)
        {
            return new Person[0];
        }

        // looping through the credits
        for (int i = 0; i < creditsKeys.getNumberOfElements(); i ++)
        {
            CastCredit[] currentCast = (CastCredit[])((CreditsMetadata) creditsTable.get((int)creditsKeys.get(i))).getCast();

            // looping through a singular credit
            for (int j = 0; j < currentCast.length; j ++)
            {
                // if the cast member has not been added to the hashmap, hten create a new entry for them
                if (allCast.get(currentCast[j].getID()) == null)
                {
                    allCast.add(currentCast[j].getID(), new CastMovieCount(new Person(currentCast[j].getID(), currentCast[j].getName(), currentCast[j].getProfilePath())));
                    castIds.add(currentCast[j].getID());
                }
                // otherwise incremenet the number of movies that they have been in by 1
                else
                {
                    ((CastMovieCount)allCast.get(currentCast[j].getID())).incrementMovieCount();
                }
            }
        };

        // sort it in descending order using a quicksort algorithm
        quickSortCast(castIds, allCast, 0, castIds.getNumberOfElements() - 1);

        int limit = numResults;
        
        if (castIds.getNumberOfElements() < numResults)
        {
            limit = castIds.getNumberOfElements();
        }

        Person[] returnValue = new Person[limit];

        // transfer the values in the hashmap to an array
        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = ((CastMovieCount)allCast.get((int)castIds.get(i))).getPerson();
        }
        
        return returnValue;
    }

    // the quick sort, multiple iterations have to be used due to different conditions htat need to be checked
    // in this case it is getMovieCount(), however others need to be sorted by order or id
    public void quickSortCast(ArrayList<Integer> arrayToSort, HashMap hashmap, int left, int right) 
    {
        // used to determine whether we are done (like a base case to stop the recursion)
        if (left < right) 
        {
            // find the pivot while calling an iteration of the quick sort
            int pivot = sortIterationCast(arrayToSort, hashmap, left, right);
    
            // recursively call quicksort on either side of the pivot
            quickSortCast(arrayToSort, hashmap, left, pivot - 1);
            quickSortCast(arrayToSort, hashmap, pivot + 1, right);
        }
    }

    @SuppressWarnings("unchecked")
    int sortIterationCast(ArrayList<Integer> arrayToSort, HashMap hashmap, int left, int right) 
    {
        // setting the pivot to the right-most value
        int pivot = ((CastMovieCount)hashmap.get((int)arrayToSort.get(right))).getMovieCount();
        int counter = (left - 1);
    
        //looping through all of the necessary values that need sorting
        for (int i = left; i < right; i++) 
        {
            // condition to sort the array list into descending order
            if (((CastMovieCount)hashmap.get((int)arrayToSort.get(i))).getMovieCount() >= pivot) 
            {
                counter += 1;
                int temp = (int)arrayToSort.get(counter);

                // swapping the values in the arraylist using the temp value as one is overwritten and thus needs to be stored
                arrayToSort.set(counter, arrayToSort.get(i));
                arrayToSort.set(i, temp);
            }
        }

        int returnValue = counter + 1;

        // doing the same thing in the loop however this is the last iteration
        int temp = (int)arrayToSort.get(returnValue);

        arrayToSort.set(returnValue, (int)arrayToSort.get(right));
        arrayToSort.set(right, temp);

        return returnValue;
    }

    /**
     * Get the number of credits for a given cast member. If the cast member has
     * multiple roles within the film, then they would get a credit per role
     * played. For example, if a cast member performed as 2 roles in the same film,
     * then this would count as 2 credits.
     * 
     * @param castID A cast ID representing the cast member to be found
     * @return The number of credits the given cast member has. If the cast member
     *         cannot be found, return -1
     */
    @Override
    public int getNumCastCredits(int castID) 
    {
        int returnValue = 0;

        // looping through the credits
        for (int i = 0; i < creditsKeys.getNumberOfElements(); i ++)
        {
            CastCredit[] currentCast = (CastCredit[])((CreditsMetadata) creditsTable.get((int)creditsKeys.get(i))).getCast();

            // looping through a cast
            for (int j = 0; j < currentCast.length; j ++)
            {
                // if the cast member has the same cast id as the one in the cast array then add one to their number of cast credits
                if (currentCast[j].getID() == castID)
                {
                    returnValue += 1;
                }
            }
        }
        
        if (returnValue == 0)
        {
            return -1;
        }

        return returnValue;
    }
}
