
import java.time.LocalDate;
class Movie {
    private int       id;
    private String    title;
    private String    director;
    private LocalDate releaseDate;
    private double    rating;   // 0.0 – 10.0

    public Movie(int id, String title, String director, LocalDate releaseDate, double rating) {
        this.id          = id;
        this.title       = title;
        this.director    = director;
        this.releaseDate = releaseDate;
        this.rating      = rating;
    }

    // Getters
    public int       getId()          { return id; }
    public String    getTitle()       { return title; }
    public String    getDirector()    { return director; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public double    getRating()      { return rating; }

    // Setters
    public void setTitle(String title)             { this.title = title; }
    public void setDirector(String director)       { this.director = director; }
    public void setReleaseDate(LocalDate date)     { this.releaseDate = date; }
    public void setRating(double rating)           { this.rating = rating; }

    // Hiển thị rút gọn
    public String toShortString() {
        return String.format("%-4d | %-30s | %-20s | %-12s | %.1f ⭐",
                id, title, director, releaseDate, rating);
    }

    // Hiển thị chi tiết (
    @Override
    public String toString() {
        return String.format(
                "┌─────────────────────────────────────┐%n" +
                        "│ ID       : %-26d │%n" +
                        "│ Tên phim : %-26s │%n" +
                        "│ Đạo diễn : %-26s │%n" +
                        "│ Phát hành: %-26s │%n" +
                        "│ Rating   : %-26s │%n" +
                        "└─────────────────────────────────────┘",
                id, title, director, releaseDate, rating + " / 10.0");
    }
}