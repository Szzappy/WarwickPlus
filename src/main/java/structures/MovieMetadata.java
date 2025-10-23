package structures;

import java.time.LocalDate;

import stores.Genre;
import stores.Company;

public class MovieMetadata 
{
    // All properties that a movie has (its metadata)
    String title, originalTitle, overview, tagline, status, originalLanguage, homepage, poster, imdbID;
    Genre[] genres;
    LocalDate release;
    long budget, revenue;
    String[] languages;
    double runtime;
    boolean adult, video;
    int collectionID;
    double popularity;
    ArrayList<Company> productionCompanies;
    ArrayList<String> productionCountries;
    double voteAverage;
    int voteCount;

    int numberOFReviews;

    // constructor for MovieMetadata
    public MovieMetadata(String title, String originalTitle, String overview, String tagline, String status, Genre[] genres, LocalDate release, long budget, long revenue, String[] languages, String originalLanguage, double runtime, String homepage, boolean adult, boolean video, String poster)
    {
        this.title = title;
        this.originalTitle = originalTitle;
        this.overview = overview;
        this.tagline = tagline;
        this.status = status;
        this.originalLanguage = originalLanguage;
        this.homepage = homepage;
        this.poster = poster;
        this.genres = genres;
        this.release = release;
        this.budget = budget;
        this.revenue = revenue;
        this.languages = languages;
        this.runtime = runtime;
        this.adult = adult;
        this.video = video;

        this.productionCompanies = new ArrayList<>(20);
        this.productionCountries = new ArrayList<>(20);

        this.popularity = 0.0;
    }

    // getters for all of the values in our Movie metadata
    public String getTitle()
    {
        return this.title;
    }

    public String getOriginalTitle()
    {
        return this.originalTitle;
    }

    public String getOverview()
    {
        return this.overview;
    }

    public String getTagline()
    {
        return this.tagline;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getOriginalLanguage()
    {
        return this.originalLanguage;
    }

    public String getHomepage()
    {
        return this.homepage;
    }

    public String getPoster()
    {
        return this.poster;
    }

    public Genre[] getGenres()
    {
        return this.genres;
    }

    public LocalDate getRelease()
    {
        return this.release;
    }

    public long getBudget()
    {
        return this.budget;
    }

    public long getRevenue()
    {
        return this.revenue;
    }

    public String[] getLanguages()
    {
        return this.languages;
    }

    public double getRuntime()
    {
        return this.runtime;
    }

    public boolean getAdult()
    {
        return this.adult;
    }

    public boolean getVideo()
    {
        return this.video;
    }

    public int getCollectionID()
    {
        return this.collectionID;
    }

    public String getImdbID()
    {
        return this.imdbID;
    }

    public double getPopularity()
    {
        return this.popularity;
    }

    public Company[] getProductionCompanies()
    {
        return productionCompanies.getCompanyArrayFromArrayList(productionCompanies.getNumberOfElements());
    }

    public String[] getProductionCountries()
    {
        return productionCountries.getStringArrayFromArrayList(productionCountries.getNumberOfElements());
    }

    public double getVoteAverage()
    {
        return this.voteAverage;
    }

    public int getVoteCount()
    {
        return this.voteCount;
    }
    

    // setters
    public void setCollectionID(int newValue)
    {
        this.collectionID = newValue;
    }

    public void setImdbID(String newValue)
    {
        this.imdbID = newValue;
    }

    public void setPopularity(double newValue)
    {
        this.popularity = newValue;
    }

    public void addProductionCompany(Company valueToAdd)
    {
        this.productionCompanies.add(valueToAdd);
    }

    public void addProductionCountry(String valueToAdd)
    {
        this.productionCountries.add(valueToAdd);
    }

    public void setVoteCountAndAverage(double newAverage, int newCount)
    {
        this.voteCount = newCount;
        this.voteAverage = newAverage;
    }
}