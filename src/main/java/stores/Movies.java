package stores;

import java.time.LocalDate;

import interfaces.IMovies;
import structures.*;

public class Movies implements IMovies{
    Stores stores;

    // a hashmap for all of the movies being stored
    HashMap table;
    // an integer arraylist storing all of the keys so that it is faster to iterate through movies as 
    // we immediately can go to the next item instead of iterating through wasted space
    ArrayList<Integer> keys;

    // a hashmap storing all of the collections
    HashMap collectionTable;
    // an array list for the keys which has the same purpose as the keys array list above
    ArrayList<Integer> collectionKeys;

    /**
     * The constructor for the Movies data store. This is where you should
     * initialise your data structures.
     * @param stores An object storing all the different key stores,
     *               including itself
     */
    public Movies(Stores stores) {
        this.stores = stores;
        
        // declaring the size of the hashmap to be a prime number that also gives a load factor of about 70-75% (1000/1381)
        // which should mean that a lookup can be done in O(1)
        table = new HashMap<>(1381);

        // as there are only 1000 movies, only 1000 keys are needed.
        keys = new ArrayList<>(1000);

        // same principle as the ones declared before
        collectionTable = new HashMap<>(1381);
        collectionKeys = new ArrayList<>(1000);
    }

    /**
     * Adds data about a film to the data structure
     * 
     * @param id               The unique ID for the film
     * @param title            The English title of the film
     * @param originalTitle    The original language title of the film
     * @param overview         An overview of the film
     * @param tagline          The tagline for the film (empty string if there is no
     *                         tagline)
     * @param status           Current status of the film
     * @param genres           An array of Genre objects related to the film
     * @param release          The release date for the film
     * @param budget           The budget of the film in US Dollars
     * @param revenue          The revenue of the film in US Dollars
     * @param languages        An array of ISO 639 language codes for the film
     * @param originalLanguage An ISO 639 language code for the original language of
     *                         the film
     * @param runtime          The runtime of the film in minutes
     * @param homepage         The URL to the homepage of the film
     * @param adult            Whether the film is an adult film
     * @param video            Whether the film is a "direct-to-video" film
     * @param poster           The unique part of the URL of the poster (empty if
     *                         the URL is not known)
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @SuppressWarnings("unchecked")
    @Override
    public boolean add(int id, String title, String originalTitle, String overview, String tagline, String status, Genre[] genres, LocalDate release, long budget, long revenue, String[] languages, String originalLanguage, double runtime, String homepage, boolean adult, boolean video, String poster) 
    {
        // checks to see if the movie has already been added
        if (table.get(id) != null)
        {
            return false;
        }
        
        // adding the key to the keys arrayList
        keys.add(id);

        // adding the movie to the movie table with the movie id as the key and Movie metadata as the value (stores all of the information about a film)
        table.add(id, new MovieMetadata(title, originalTitle, overview, tagline, status, genres, release, budget, revenue, languages, originalLanguage, runtime, homepage, adult, video, poster));
        return true;
    }

    @SuppressWarnings("unchecked")
    public boolean getMovieExists(int movieid)
    {
        // if we can find the movie in the hashtable then it exists
        // using hashtable instead of array list as the lookup time for the hashtable is O(1) which is better than 
        // iterating through the list which is O(n)
        if (table.get(movieid) != null)
            return true;

        return false;
    }

    /**
     * Removes a film from the data structure, and any data
     * added through this class related to the film
     * 
     * @param id The film ID
     * @return TRUE if the film has been removed successfully, FALSE otherwise
     */
    @Override
    public boolean remove(int id) 
    {
        // remove the value from the table as well as the keys array list
        return table.removeV(id) && keys.remove(id);
    }  

    /**
     * Gets all the IDs for all films
     * 
     * @return An array of all film IDs stored
     */
    @Override
    public int[] getAllIDs() 
    {
        // converts our arrayList into an array, needs to be done as the array list has empty elements at the end and so they 
        // must be removed
        return keys.getIntArrayFromArrayList(keys.getNumberOfElements());
    }

    /**
     * Finds the film IDs of all films released within a given range. If a film is
     * released either on the start or end dates, then that film should not be
     * included
     * 
     * @param start The start point of the range of dates
     * @param end   The end point of the range of dates
     * @return An array of film IDs that were released between start and end
     */
    @Override
    public int[] getAllIDsReleasedInRange(LocalDate start, LocalDate end) 
    {
        ArrayList newIds = new ArrayList<>(100);

        // looping through all of the movies to check if their release date is after the start AND before the end
        for (int i = 0; i < keys.getNumberOfElements(); i ++)
        {
            LocalDate releasDate = ((MovieMetadata)table.get((int) keys.get(i))).getRelease();

            // if the movie fulfills this requirement, then add it to the arrayList
            if (releasDate.isAfter(start) && releasDate.isBefore(end))
            {
                newIds.add((int) keys.get(i));
            }
        }
        
        // convert to an int[] array and return
        return newIds.getIntArrayFromArrayList(newIds.getNumberOfElements());
    }

    /**
     * Gets the title of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The title of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getTitle(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // if it does then return the title
        return ((MovieMetadata)table.get(id)).getTitle();
    }

    /**
     * Gets the original title of a particular film, given the ID number of that
     * film
     * 
     * @param id The movie ID
     * @return The original title of the requested film. If the film cannot be
     *         found, then return null
     */
    @Override
    public String getOriginalTitle(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // if it does, return the original title
        return ((MovieMetadata)table.get(id)).getOriginalTitle();
    }

    /**
     * Gets the overview of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The overview of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getOverview(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // if it does then return the overview
        return ((MovieMetadata)table.get(id)).getOverview();
    }

    /**
     * Gets the tagline of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The tagline of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getTagline(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // if it does then return the tagline
        return ((MovieMetadata)table.get(id)).getTagline();
    }

    /**
     * Gets the status of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The status of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getStatus(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // if so, then return the status
        return ((MovieMetadata)table.get(id)).getStatus();
    }

    /**
     * Gets the genres of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The genres of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public Genre[] getGenres(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // if it exists, then return the genres array
        return ((MovieMetadata)table.get(id)).getGenres();
    }

    /**
     * Gets the release date of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The release date of the requested film. If the film cannot be found,
     *         then return null
     */
    @Override
    public LocalDate getRelease(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // return the release date if so
        return ((MovieMetadata)table.get(id)).getRelease();
    }

    /**
     * Gets the budget of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The budget of the requested film. If the film cannot be found, then
     *         return -1
     */
    @Override
    public long getBudget(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return -1;
        
        // return the budget if it exists
        return ((MovieMetadata)table.get(id)).getBudget();
    }

    /**
     * Gets the revenue of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The revenue of the requested film. If the film cannot be found, then
     *         return -1
     */
    @Override
    public long getRevenue(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return -1;
        
        // if so, return the revenue
        return ((MovieMetadata)table.get(id)).getRevenue();
    }

    /**
     * Gets the languages of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The languages of the requested film. If the film cannot be found,
     *         then return null
     */
    @Override
    public String[] getLanguages(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // if it does, return the languages string array
        return ((MovieMetadata)table.get(id)).getLanguages();
    }

    /**
     * Gets the original language of a particular film, given the ID number of that
     * film
     * 
     * @param id The movie ID
     * @return The original language of the requested film. If the film cannot be
     *         found, then return null
     */
    @Override
    public String getOriginalLanguage(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // return the original language
        return ((MovieMetadata)table.get(id)).getOriginalLanguage();
    }

    /**
     * Gets the runtime of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The runtime of the requested film. If the film cannot be found, then
     *         return -1
     */
    @Override
    public double getRuntime(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return -1;
        
        // return the runtime if so
        return ((MovieMetadata)table.get(id)).getRuntime();
    }

    /**
     * Gets the homepage of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The homepage of the requested film. If the film cannot be found, then
     *         return null
     */
    @Override
    public String getHomepage(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // return the homepage if the movie exists
        return ((MovieMetadata)table.get(id)).getHomepage();
    }

    /**
     * Gets weather a particular film is classed as "adult", given the ID number of
     * that film
     * 
     * @param id The movie ID
     * @return The "adult" status of the requested film. If the film cannot be
     *         found, then return false
     */
    @Override
    public boolean getAdult(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return false;
        
        // return adult variable if it exists
        return ((MovieMetadata)table.get(id)).getAdult();
    }

    /**
     * Gets weather a particular film is classed as "direct-to-video", given the ID
     * number of that film
     * 
     * @param id The movie ID
     * @return The "direct-to-video" status of the requested film. If the film
     *         cannot be found, then return false
     */
    @Override
    public boolean getVideo(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return false;
        
        // return video boolean if so
        return ((MovieMetadata)table.get(id)).getVideo();
    }

    /**
     * Gets the poster URL of a particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The poster URL of the requested film. If the film cannot be found,
     *         then return null
     */
    @Override
    public String getPoster(int id) 
    {
        // checking if the movie exists
        if (((MovieMetadata)table.get(id)) == null)
            return null;
        
        // return the poser if it does
        return ((MovieMetadata)table.get(id)).getPoster();
    }

    /**
     * Sets the average IMDb score and the number of reviews used to generate this
     * score, for a particular film
     * 
     * @param id          The movie ID
     * @param voteAverage The average score on IMDb for the film
     * @param voteCount   The number of reviews on IMDb that were used to generate
     *                    the average score for the film
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean setVote(int id, double voteAverage, int voteCount) 
    {
        // if the movie does not exists then return false
        if (table.get(id) == null)
        {
            return false;
        }

        // otherwise add the vote count and average to the film
        ((MovieMetadata)table.get(id)).setVoteCountAndAverage(voteAverage, voteCount);
        return true;
    }

    /**
     * Gets the average score for IMDb reviews of a particular film, given the ID
     * number of that film
     * 
     * @param id The movie ID
     * @return The average score for IMDb reviews of the requested film. If the film
     *         cannot be found, then return -1
     */
    @Override
    public double getVoteAverage(int id) 
    {
        // if the movie does not exist check
        if (table.get(id) == null)
        {
            return -1;
        }

        // return the vote average
        return ((MovieMetadata)table.get(id)).getVoteAverage();
    }

    /**
     * Gets the amount of IMDb reviews used to generate the average score of a
     * particular film, given the ID number of that film
     * 
     * @param id The movie ID
     * @return The amount of IMDb reviews used to generate the average score of the
     *         requested film. If the film cannot be found, then return -1
     */
    @Override
    public int getVoteCount(int id) 
    {
        if (table.get(id) == null)
        {
            return -1;
        }

        return ((MovieMetadata)table.get(id)).getVoteCount();
    }

    /**
     * Adds a given film to a collection. The collection is required to have an ID
     * number, a name, and a URL to a poster for the collection
     * 
     * @param filmID                 The movie ID
     * @param collectionID           The collection ID
     * @param collectionName         The name of the collection
     * @param collectionPosterPath   The URL where the poster can
     *                               be found
     * @param collectionBackdropPath The URL where the backdrop can
     *                               be found
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @SuppressWarnings("unchecked")
    @Override
    public boolean addToCollection(int filmID, int collectionID, String collectionName, String collectionPosterPath, String collectionBackdropPath) 
    {
        // check if the film exists
        if (table.get(filmID) == null)
        {
            return false;
        }

        // if the collection does not yet exist, create the collection
        if (collectionTable.get(collectionID) == null)
        {
            collectionTable.add(collectionID, new CollectionMetadata(collectionName, collectionPosterPath, collectionBackdropPath));
            collectionKeys.add(collectionID);
        }

        // add the film to the collection and store the result of the operation in 'result'
        boolean result = ((CollectionMetadata)collectionTable.get(collectionID)).addFilm(filmID);

        // setting the collection id of the movie
        ((MovieMetadata)table.get(filmID)).setCollectionID(collectionID);
        
        return result;
    }

    /**
     * Get all films that belong to a given collection
     * 
     * @param collectionID The collection ID to be searched for
     * @return An array of film IDs that correspond to the given collection ID. If
     *         there are no films in the collection ID, or if the collection ID is
     *         not valid, return an empty array.
     */
    @Override
    public int[] getFilmsInCollection(int collectionID) 
    {
        // if the collection does not exist, or there are no films in the collection, return an empty array
        if (collectionTable.get(collectionID) == null || ((CollectionMetadata)collectionTable.get(collectionID)).getFilmIds().getNumberOfElements() == 0)
        {
            return new int[0];
        }

        // otherwise return the films in the collection
        return ((CollectionMetadata)collectionTable.get(collectionID)).getFilmIdsAsArray();
    }

    /**
     * Gets the name of a given collection
     * 
     * @param collectionID The collection ID
     * @return The name of the collection. If the collection cannot be found, then
     *         return null
     */
    @Override
    public String getCollectionName(int collectionID) 
    {
        // if the collection does not exist check
        if (collectionTable.get(collectionID) == null)
        {
            return null;
        }

        // return the collection name
        return ((CollectionMetadata)collectionTable.get(collectionID)).getCollectionName();
    }

    /**
     * Gets the poster URL for a given collection
     * 
     * @param collectionID The collection ID
     * @return The poster URL of the collection. If the collection cannot be found,
     *         then return null
     */
    @Override
    public String getCollectionPoster(int collectionID) 
    {
        // if the collection does not exist check
        if (collectionTable.get(collectionID) == null)
        {
            return null;
        }

        // return the collection poster
        return ((CollectionMetadata)collectionTable.get(collectionID)).getCollectionPosterPath();
    }

    /**
     * Gets the backdrop URL for a given collection
     * 
     * @param collectionID The collection ID
     * @return The backdrop URL of the collection. If the collection cannot be
     *         found, then return null
     */
    @Override
    public String getCollectionBackdrop(int collectionID) 
    {
        // if the collection doesn't exist check
        if (collectionTable.get(collectionID) == null)
        {
            return null;
        }

        // return the collection backdrop
        return ((CollectionMetadata)collectionTable.get(collectionID)).getCollectionBackdropPath();
    }

    /**
     * Gets the collection ID of a given film
     * 
     * @param filmID The movie ID
     * @return The collection ID for the requested film. If the film cannot be
     *         found, then return -1
     */
    @Override
    public int getCollectionID(int filmID) 
    {
        // check if the film exists
        if (table.get(filmID) == null)
        {
            return -1;
        }

        // return collection id of the film
        return ((MovieMetadata)table.get(filmID)).getCollectionID();
    }

    /**
     * Sets the IMDb ID for a given film
     * 
     * @param filmID The movie ID
     * @param imdbID The IMDb ID
     * @return TRUE if the data able to be set, FALSE otherwise
     */
    @Override
    public boolean setIMDB(int filmID, String imdbID) 
    {
        // check if the film exists
        if (table.get(filmID) == null)
        {
            return false;
        }

        // set the imdb of the film
        ((MovieMetadata)table.get(filmID)).setImdbID(imdbID);
        return true;
    }

    /**
     * Gets the IMDb ID for a given film
     * 
     * @param filmID The movie ID
     * @return The IMDb ID for the requested film. If the film cannot be found,
     *         return null
     */
    @Override
    public String getIMDB(int filmID) 
    {
        // check if the film exists
        if (table.get(filmID) == null)
        {
            return null;
        }

        // get the imdb from the film
        return ((MovieMetadata)table.get(filmID)).getImdbID();
    }

    /**
     * Sets the popularity of a given film. If the popularity for a film already exists, replace it with the new value
     * 
     * @param id         The movie ID
     * @param popularity The popularity of the film
     * @return TRUE if the data able to be set, FALSE otherwise
     */
    @Override
    public boolean setPopularity(int id, double popularity) 
    {
        // check if the film exists
        if (table.get(id) == null)
        {
            return false;
        }

        // set he popularity of the film
        ((MovieMetadata)table.get(id)).setPopularity(popularity);;
        return true;
    }

    /**
     * Gets the popularity of a given film
     * 
     * @param id The movie ID
     * @return The popularity value of the requested film. If the film cannot be
     *         found, then return -1.0. If the popularity has not been set, return 0.0
     */
    @Override
    public double getPopularity(int id) 
    {
        // check if the film exists
        if (table.get(id) == null)
        {
            return -1;
        }

        // get the popularity
        return ((MovieMetadata)table.get(id)).getPopularity();
    }

    /**
     * Adds a production company to a given film
     * 
     * @param id      The movie ID
     * @param company A Company object that represents the details on a production
     *                company
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean addProductionCompany(int id, Company company) 
    {
        // check if the film exists
        if (table.get(id) == null)
        {
            return false;
        }

        // add the productio company to a film
        ((MovieMetadata)table.get(id)).addProductionCompany(company);
        return true;
    }

    /**
     * Adds a production country to a given film
     * 
     * @param id      The movie ID
     * @param country A ISO 3166 string containing the 2-character country code
     * @return TRUE if the data able to be added, FALSE otherwise
     */
    @Override
    public boolean addProductionCountry(int id, String country) 
    {
        // check if the film exists
        if (table.get(id) == null)
        {
            return false;
        }

        // if the film exists, add teh production country
        ((MovieMetadata)table.get(id)).addProductionCountry(country);
        return true;
    }

    /**
     * Gets all the production companies for a given film
     * 
     * @param id The movie ID
     * @return An array of Company objects that represent all the production
     *         companies that worked on the requested film. If the film cannot be
     *         found, then return null
     */
    @Override
    public Company[] getProductionCompanies(int id) 
    {
        // check if the film exists
        if (table.get(id) == null)
        {
            return null;
        }

        // return the production companies
        return ((MovieMetadata)table.get(id)).getProductionCompanies();
    }

    /**
     * Gets all the production companies for a given film
     * 
     * @param id The movie ID
     * @return An array of Strings that represent all the production countries (in
     *         ISO 3166 format) that worked on the requested film. If the film
     *         cannot be found, then return null
     */
    @SuppressWarnings("unchecked")
    @Override
    public String[] getProductionCountries(int id) 
    {
        // check if the film exists
        if (table.get(id) == null)
        {
            return null;
        }

        // if so then get the production companies
        return ((MovieMetadata)table.get(id)).getProductionCountries();
    }

    /**
     * States the number of movies stored in the data structure
     * 
     * @return The number of movies stored in the data structure
     */
    @Override
    public int size() 
    {
        // return the number of elements in keys, i.e. the number of movies
        return keys.getNumberOfElements();
    }

    /**
     * Produces a list of movie IDs that have the search term in their title,
     * original title or their overview
     * 
     * @param searchTerm The term that needs to be checked
     * @return An array of movie IDs that have the search term in their title,
     *         original title or their overview. If no movies have this search term,
     *         then an empty array should be returned
     */
    @SuppressWarnings("unchecked")
    @Override
    public int[] findFilms(String searchTerm) 
    {
        // the list of films that we will return
        ArrayList<Integer> validFilmList = new ArrayList<>(200);

        for (int i = 0; i < keys.getNumberOfElements(); i ++)
        {
            // find that particular film and store its metadata in 'dataToSearch'
            int id = (int)keys.get(i);
            MovieMetadata dataToSearch = (MovieMetadata) table.get(id);

            // the variables we will check through
            String title = dataToSearch.getTitle();
            String originalTitle = dataToSearch.getOriginalTitle();
            String overview = dataToSearch.getOverview();

            // if any of these contain the search term, then add that film id to 'validFilmList'
            if (title.contains(searchTerm) || originalTitle.contains(searchTerm) || overview.contains(searchTerm))
            {
                validFilmList.add(id);
            }
        }

        // convert to an int[] array and return
        return validFilmList.getIntArrayFromArrayList(validFilmList.getNumberOfElements());
    }
}