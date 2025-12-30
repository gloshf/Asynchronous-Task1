import java.time.Year;

public abstract class ContentItem {
    protected int id;
    protected static int idGen;
    protected String title;
    protected int year;
    protected int durationMinutes;

    public ContentItem(String title, int year, int durationMinutes) {
        this.id = idGen++;
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    public void setTitle(String title){
        this.title = title;
        if(this.title == null ||  this.title.isEmpty()){
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
    }
    public void setYear(int year){
        this.year = year;
        int currentYear = Year.now().getValue();
        if(this.year < 1990 ||  this.year > currentYear ){
            throw new IllegalArgumentException("Year must be between 1990 and CurrentYear");
        }
    }
    public void setDurationMinutes(int durationMinutes){
        this.durationMinutes = durationMinutes;
        if(this.durationMinutes <= 0){
            throw new IllegalArgumentException("Duration minutes must be greater than 0");
        }
    }

    public int getAge(int currentYear){
        return(currentYear - year);
    }

    public abstract double getLicenseCost(int currentYear);

    public String toString(){
        return "id: " + id + ", title: " + title + ", year: " + year + ", duration: " + durationMinutes;
    }

}

