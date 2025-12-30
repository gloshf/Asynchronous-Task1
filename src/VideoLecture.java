public class VideoLecture extends ContentItem implements Downloadable {
    String quality;

    public VideoLecture(String title, int year, int durationMinutes, String quality) {
        super(title, year, durationMinutes);
        setQuality(quality);
    }

    public String getQuality() {
        return quality;
    }
    public void setQuality(String quality) {
        this.quality = quality;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int ageFactor;
        if(getAge(currentYear)<=2){
            ageFactor = 5;
        }
        else{
            ageFactor = 2;
        }
        return 0.05 * durationMinutes + ageFactor;
    }

    @Override
    public String toString() {
        return "VideoLecture{" + super.toString() +  ", quality='" + quality + '\'' +  '}';
    }

    @Override
    public void download() {
        System.out.println("Downloading video in " + quality + "...");
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 3;
    }

}
