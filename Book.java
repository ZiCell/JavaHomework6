public class Book {
    public String title;
    public int releaseYear;
    public Author author;
    public int pages;

    public Book(String title, Author author, int releaseYear, int pages) {
        this.title = title;
        this.author = author;
        this.releaseYear = releaseYear;
        this.pages = pages;
    }

    public boolean isBig() {
        return pages > 500;
    }

    public boolean matches(String word) {
        return title.contains(word) || author.name.contains(word) || author.surname.contains(word);
    }

    public int estimatePrice() {
        double sqrtRating = Math.sqrt(author.rating);
        double rawPrice = pages * 3 * sqrtRating;
        int calculatedPrice = (int) Math.floor(rawPrice);
        return Math.max(calculatedPrice, 250);
    }
}
