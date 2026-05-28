package entities;

public class Video extends Lesson {

    private String url;
    private int secondsCount;

    public Video(String title, String url, int secondsCount) {
        super(title);
        this.url = url;
        this.secondsCount = secondsCount;
    }

    public String getUrl() {
        return url;
    }

    public int getSecondsCount() {
        return secondsCount;
    }

    @Override
    public int duration() {
        return secondsCount;
    }
}