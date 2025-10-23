package structures;

public class CollectionMetadata 
{
    // information about the collection
    String collectionName, collectionPosterPath, collectionBackdropPath;
    ArrayList<Integer> filmIds;

    // constructor
    public CollectionMetadata(String collectionName, String collectionPosterPath, String collecitonBackdropPath)
    {
        this.collectionName = collectionName;
        this.collectionPosterPath = collectionPosterPath;
        this.collectionBackdropPath = collecitonBackdropPath;

        filmIds = new ArrayList<Integer>(20);
    }

    // checks if a film isn't already in the arrayList and then if so adds it
    public boolean addFilm(int filmId)
    {
        if (filmIds.get(filmId) != null)
            return false;

        filmIds.add(filmId);
        return true;
    }

    // getters
    public ArrayList getFilmIds()
    {
        return filmIds;
    }

    public int[] getFilmIdsAsArray()
    {
        return filmIds.getIntArrayFromArrayList(filmIds.getNumberOfElements());
    }

    public String getCollectionName()
    {
        return this.collectionName;
    }

    public String getCollectionPosterPath()
    {
        return this.collectionPosterPath;
    }

    public String getCollectionBackdropPath()
    {
        return this.collectionBackdropPath;
    }

}
