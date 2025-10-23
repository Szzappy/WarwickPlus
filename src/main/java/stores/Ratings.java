package stores;

import java.time.LocalDateTime;

import interfaces.IRatings;
import structures.*;

public class Ratings implements IRatings {
    Stores stores;

    HashMap reviewTable;
    ArrayList<String[]> reviewIds;

    /**
     * The constructor for the Ratings data store. This is where you should
     * initialise your data structures.
     * @param stores An object storing all the different key stores,
     *               including itself
     */
    public Ratings(Stores stores) {
        this.stores = stores;
        
        // this gives a load factor of approximately 70%
        reviewTable = new HashMap<>(23201); 
        reviewIds = new ArrayList<>(1000);
    }

    /**
     * Adds a rating to the data structure. The rating is made unique by its user ID
     * and its movie ID
     * 
     * @param userID    The user ID
     * @param movieID   The movie ID
     * @param rating    The rating gave to the film by this user (between 0 and 5
     *                  inclusive)
     * @param timestamp The time at which the rating was made
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    
    @SuppressWarnings("unchecked")
    @Override
    public boolean add(int userid, int movieid, float rating, LocalDateTime timestamp) 
    {
        // the key for our hashmap is the user id, then a comma (so it can be split using string.split(",") and then the movie id)
        // this is because if i were to use movie id as the key or user id, the lookup for they key would be O(1) however
        // the lookup for a movie's reviews would be O(n^2) so with this it means that both are now O(n)
        String key = userid + "," + movieid;

        // checking if the key has already been added, a review has already been made by that person for that movie
        if ((Review)reviewTable.get(key) != null)
        {
            return false;
        }

        reviewTable.add(key, new Review(userid, movieid, rating, timestamp));

        // review ids stores an array containing the user id at index 0 and movie id at index 1
        String[] splitKey = key.split(",");
        reviewIds.add(splitKey);

        return true;
    }

    /**
     * Removes a given rating, using the user ID and the movie ID as the unique
     * identifier
     * 
     * @param userID  The user ID
     * @param movieID The movie ID
     * @return TRUE if the data was removed successfully, FALSE otherwise
     */
    @Override
    public boolean remove(int userid, int movieid) 
    {
        // removes the review 
        reviewIds.remove(new String(userid + "," + movieid).split(","));
        return reviewTable.removeV(new String(userid + "," + movieid));
    }

    /**
     * Sets a rating for a given user ID and movie ID. Therefore, should the given
     * user have already rated the given movie, the new data should overwrite the
     * existing rating. However, if the given user has not already rated the given
     * movie, then this rating should be added to the data structure
     * 
     * @param userID    The user ID
     * @param movieID   The movie ID
     * @param rating    The new rating to be given to the film by this user (between
     *                  0 and 5 inclusive)
     * @param timestamp The time at which the rating was made
     * @return TRUE if the data able to be added/updated, FALSE otherwise
     */
    @Override
    public boolean set(int userid, int movieid, float rating, LocalDateTime timestamp) 
    {
        // checks to see if the review exists and if it does then it resets the review
        if ((Review)reviewTable.get(new String(userid + "," + movieid)) == null)
        {
            return false;
        }

        ((Review)reviewTable.get(new String(userid + "," + movieid))).Reset(userid, movieid, rating, timestamp);

        return true;
    }

    /**
     * Get all the ratings for a given film
     * 
     * @param movieID The movie ID
     * @return An array of ratings. If there are no ratings or the film cannot be
     *         found, then return an empty array
     */
    
    @SuppressWarnings("unchecked")
    @Override
    public float[] getMovieRatings(int movieid) 
    {
        ArrayList validValues = new ArrayList<>(300); 

        // looping through all of the reviews
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            String checkValue = String.valueOf(movieid);

            // if the second value in the array matches the movie id then that review is of the movie being searched
            if (((String[])reviewIds.get(i))[1].equals(checkValue))
            {
                String hashSearchValue = ((String[])reviewIds.get(i))[0] + "," + ((String[])reviewIds.get(i))[1];

                validValues.add(((Review)reviewTable.get(hashSearchValue)).getRating());
            }
        }

        return validValues.getFloatArrayFromArrayList(validValues.getNumberOfElements());
    }

    /**
     * Get all the ratings for a given user
     * 
     * @param userID The user ID
     * @return An array of ratings. If there are no ratings or the user cannot be
     *         found, then return an empty array
     */
    @Override
    public float[] getUserRatings(int userid) 
    {
        ArrayList validValues = new ArrayList<>(300); 

        // same thing done for movie ids however this time check the 0th index wihch is where the user id is stored
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            String checkValue = String.valueOf(userid);

            if (((String[])reviewIds.get(i))[0].equals(checkValue))
            {
                String hashSearchValue = ((String[])reviewIds.get(i))[0] + "," + ((String[])reviewIds.get(i))[1];

                validValues.add(((Review)reviewTable.get(hashSearchValue)).getRating());
            }
        }

        return validValues.getFloatArrayFromArrayList(validValues.getNumberOfElements());
    }

    /**
     * Get the average rating for a given film
     * 
     * @param movieID The movie ID
     * @return Produces the average rating for a given film. 
     *         If the film cannot be found in ratings, but does exist in the movies store, return 0.0f. 
     *         If the film cannot be found in ratings or movies stores, return -1.0f.
     */
    @Override
    public float getMovieAverageRating(int movieid) 
    {
        float totalRatings = 0;
        int numberOfRatings = 0;

        // looping through the reviews
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            String checkValue = String.valueOf(movieid);

            // checking to see if a review is of the one with the movie id being searched and if so then add it to the total
            if (((String[])reviewIds.get(i))[1].equals(checkValue))
            {
                String tableValue = ((String[])reviewIds.get(i))[0] + "," + ((String[])reviewIds.get(i))[1];

                totalRatings += ((Review)reviewTable.get(tableValue)).getRating();
                numberOfRatings += 1;
            }
        }

        // checking if the movie doesn't exists in Movies.java or it has no ratingsds
        if (((Movies)this.stores.getMovies()).getMovieExists((int)movieid) == false && numberOfRatings == 0)
        {
            return -1.0f;
        }

        return totalRatings / numberOfRatings;
    }

    /**
     * Get the average rating for a given user
     * 
     * @param userID The user ID
     * @return Produces the average rating for a given user. If the user cannot be
     *         found, or there are no rating, return -1
     */
    @Override
    public float getUserAverageRating(int userid) 
    {
        float totalRatings = 0;
        int numberOfRatings = 0;

        // same thing as previous method however checking the first index again
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            String checkValue = String.valueOf(userid);

            if (((String[])reviewIds.get(i))[0].equals(checkValue))
            {
                String tableValue = ((String[])reviewIds.get(i))[0] + "," + ((String[])reviewIds.get(i))[1];

                totalRatings += ((Review)reviewTable.get(tableValue)).getRating();
                numberOfRatings += 1;
            }
        }

        if (numberOfRatings == 0)
        {
            return -1.0f;
        }

        return totalRatings / numberOfRatings;
    }

    /**
     * Gets the top N movies with the most ratings, in order from most to least
     * 
     * @param num The number of movies that should be returned
     * @return A sorted array of movie IDs with the most ratings. The array should be
     *         no larger than num. If there are less than num movies in the store,
     *         then the array should be the same length as the number of movies
     */
    @SuppressWarnings("unchecked")
    @Override
    public int[] getMostRatedMovies(int num) 
    {
        HashMap movieMap = new HashMap<>(1271);
        ArrayList movieKeys = new ArrayList<String>(400);

        // looping through the reviews
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            String checkValue = ((String[])reviewIds.get(i))[1];

            // if the movie does not exist yet, then add it 
            if (movieMap.get(Integer.parseInt(checkValue)) == null)
            {
                movieMap.add(Integer.parseInt(checkValue), new HashMapInt(0));
                movieKeys.add(Integer.parseInt(checkValue));
            }
            else
            {
                // if it already exists, then add one to the number of reviews
                ((HashMapInt)movieMap.get(Integer.parseInt(checkValue))).incrementNumber();
            }
        }

        if (movieKeys.getNumberOfElements() == 0)
        {
            return new int[0];
        }

        // sorting using a quick sort on the current movies in descending order
        quickSortInt(movieKeys, movieMap, 0, movieKeys.getNumberOfElements() - 1);

        int limit = num;
        
        if (movieKeys.getNumberOfElements() < num)
        {
            limit = movieKeys.getNumberOfElements();
        }

        int[] returnValue = new int[limit];

        // transferring the values over to an array with suitable size
        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (int)movieKeys.get(i);
        }

        return returnValue;
    }

    /**
     * Gets the top N users with the most ratings, in order from most to least
     * 
     * @param num The number of users that should be returned
     * @return A sorted array of user IDs with the most ratings. The array should be
     *         no larger than num. If there are less than num users in the store,
     *         then the array should be the same length as the number of users
     */
    @Override
    public int[] getMostRatedUsers(int num) 
    {
        HashMap userMap = new HashMap<>(1271);
        ArrayList userKeys = new ArrayList<String>(400);

        // this is very similar to the way it is done with movies however it is done with index 0 indstead of 1
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            String checkValue = ((String[])reviewIds.get(i))[0];

            if (userMap.get(Integer.parseInt(checkValue)) == null)
            {
                userMap.add(Integer.parseInt(checkValue), new HashMapInt(0));
                userKeys.add(Integer.parseInt(checkValue));
            }
            else
            {
                ((HashMapInt)userMap.get(Integer.parseInt(checkValue))).incrementNumber();
            }
        }

        if (userKeys.getNumberOfElements() == 0)
        {
            return new int[0];
        }

        quickSortInt(userKeys, userMap, 0, userKeys.getNumberOfElements() - 1);

        int limit = num;
        
        if (userKeys.getNumberOfElements() < num)
        {
            limit = userKeys.getNumberOfElements();
        }

        int[] returnValue = new int[limit];

        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (int)userKeys.get(i);
        }

        return returnValue;
    }

    // our quick sort for integer values, similar to other implementations that can be found throughout the code
    // the only thing that changes is that a different condition is being checked each time
    public void quickSortInt(ArrayList<Integer> arrayToSort, HashMap hashmap, int left, int right) 
    {
        if (left < right) 
        {
            int pivot = sortIterationInt(arrayToSort, hashmap, left, right);
    
            quickSortInt(arrayToSort, hashmap, left, pivot - 1);
            quickSortInt(arrayToSort, hashmap, pivot + 1, right);
        }
    }

    @SuppressWarnings("unchecked")
    int sortIterationInt(ArrayList<Integer> arrayToSort, HashMap hashmap, int left, int right) 
    {
        int pivot = (int)((HashMapInt)hashmap.get((int)arrayToSort.get(right))).getNumber();
        int counter = (left - 1);
    
        for (int i = left; i < right; i++) 
        {
            if (((HashMapInt)hashmap.get((int)arrayToSort.get(i))).getNumber() >= pivot) 
            {
                counter += 1;
                int temp = (int)arrayToSort.get(counter);

                arrayToSort.set(counter, arrayToSort.get(i));
                arrayToSort.set(i, temp);
            }
        }

        int returnValue = counter + 1;
        int temp = (int)arrayToSort.get(returnValue);

        arrayToSort.set(returnValue, (int)arrayToSort.get(right));
        arrayToSort.set(right, temp);

        return returnValue;
    }

    /**
     * Gets the number of ratings in the data structure
     * 
     * @return The number of ratings in the data structure
     */
    @Override
    public int size() 
    {
        // if there are no reviews
        if (reviewIds.getNumberOfElements() == 0)
        {
            return -1;
        }

        return reviewIds.getNumberOfElements();
    }

    /**
     * Get the number of ratings that a movie has
     * 
     * @param movieid The movie id to be found
     * @return The number of ratings the specified movie has. 
     *         If the movie exists in the movies store, but there
     *         are no ratings for it, then return 0. If the movie
     *         does not exist in the ratings or movies store, then
     *         return -1
     */
    @Override
    public int getNumRatings(int movieid) 
    {
        int numRatings = 0;

        // looping through the reviews to check if a it is of the movie with movie id and if so, add 1 to the number of reviews
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            String checkValue = String.valueOf(movieid);

            if (((String[])reviewIds.get(i))[1].equals(checkValue))
            {
                numRatings += 1;
            }
        }

        // if the movie doesn't exists or there are no ratings
        if (((Movies)this.stores.getMovies()).getMovieExists((int)movieid) == false && numRatings == 0)
        {
            return -1;
        }

        return numRatings;
    }

    /**
     * Get the highest average rated film IDs, in order of there average rating
     * (hightst first).
     * 
     * @param numResults The maximum number of results to be returned
     * @return An array of the film IDs with the highest average ratings, highest
     *         first. If there are less than num movies in the store,
     *         then the array should be the same length as the number of movies
     */
    @SuppressWarnings("unchecked")
    @Override
    public int[] getTopAverageRatedMovies(int numResults) 
    {
        HashMap movieMap = new HashMap<>(1271);
        ArrayList movieKeys = new ArrayList<String>(400);

        // looping through the reviews
        for (int i = 0; i < reviewIds.getNumberOfElements(); i ++)
        {
            int checkValue = Integer.parseInt(((String[])reviewIds.get(i))[1]);

            // adding up the values in the reviews
            if (movieMap.get(checkValue) == null)
            {
                float rating = ((Review)reviewTable.get(((String[])reviewIds.get(i))[0] + "," + ((String[])reviewIds.get(i))[1])).getRating();
                movieMap.add(checkValue, new HashMapInt(rating));
                movieKeys.add(checkValue);
            }
            else
            {
                float rating = ((Review)reviewTable.get(((String[])reviewIds.get(i))[0] + "," + ((String[])reviewIds.get(i))[1])).getRating();
                ((HashMapInt)movieMap.get(checkValue)).add(rating);
            }
        }

        // if there are no movies
        if (movieKeys.getNumberOfElements() == 0)
        {
            return new int[0];
        }

        // sort the averages
        quickSortAverage(movieKeys, movieMap, 0, movieKeys.getNumberOfElements() - 1);

        // add the values in the movieKeys to an array of size limit
        int limit = numResults;
        
        if (movieKeys.getNumberOfElements() < numResults)
        {
            limit = movieKeys.getNumberOfElements();
        }

        int[] returnValue = new int[limit];

        for (int i = 0; i < limit; i ++)
        {
            returnValue[i] = (int)movieKeys.get(i);
        }

        return returnValue;
    }

    // quick sort for the averages, duplicated however changed tu use .getAverage() for comparisons and not .getNumber()
    // see Credits.java for comments
    public void quickSortAverage(ArrayList<Integer> arrayToSort, HashMap hashmap, int left, int right) 
    {
        if (left < right) 
        {
            int pivot = sortIterationAverage(arrayToSort, hashmap, left, right);
    
            quickSortAverage(arrayToSort, hashmap, left, pivot - 1);
            quickSortAverage(arrayToSort, hashmap, pivot + 1, right);
        }
    }

    @SuppressWarnings("unchecked")
    int sortIterationAverage(ArrayList<Integer> arrayToSort, HashMap hashmap, int left, int right) 
    {
        float pivot = (float)((HashMapInt)hashmap.get((int)arrayToSort.get(right))).getAverage();
        int counter = (left - 1);
    
        for (int i = left; i < right; i++) 
        {
            if (((HashMapInt)hashmap.get((int)arrayToSort.get(i))).getAverage() >= pivot) 
            {
                counter += 1;
                int temp = (int)arrayToSort.get(counter);

                arrayToSort.set(counter, arrayToSort.get(i));
                arrayToSort.set(i, temp);
            }
        }

        int returnValue = counter + 1;
        int temp = (int)arrayToSort.get(returnValue);

        arrayToSort.set(returnValue, (int)arrayToSort.get(right));
        arrayToSort.set(right, temp);

        return returnValue;
    }
}
