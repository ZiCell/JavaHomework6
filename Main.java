public class Main {

    public static void main(String[] args) {
        Author author1 = new Author("Herman", "Melville", 4);
        Author author2 = new Author("J. D.", "Salinger", 9);
        Author author3 = new Author("Andy", "Weir", 16);

        Book book1 = new Book("Moby Dick", author1, 635, 1851);
        Book book2 = new Book("The Catcher in the Rye", author2, 234, 1951);
        Book book3 = new Book("The Martian", author3, 369, 2011);

        String searchWord = "the";

        System.out.println("\n*** Ищем в описании книг слово \"" + searchWord + "\" ***\n");

        System.out.println("Название книги: " + book1.title);
        System.out.println("Автор: " + book1.author.name + " " + book1.author.surname);
        System.out.println("Год издания: " + book1.releaseYear);
        System.out.println("Страниц: " + book1.pages);
        System.out.println("Цена: " + book1.estimatePrice() + " руб.");
        if (book1.isBig()) {
            System.out.println("Это большая книга.");
        } else {
            System.out.println("Это небольшая книга.");
        }
        if (book1.matches(searchWord)) {
            System.out.println("В описании этой книги есть слово '" + searchWord + "'.");
        } else {
            System.out.println("В описании этой книги нет слова '" + searchWord + "'.");
        }
        System.out.println("------------------------------------------------------------------");

        System.out.println("Название книги: " + book2.title);
        System.out.println("Автор: " + book2.author.name + " " + book2.author.surname);
        System.out.println("Год издания: " + book2.releaseYear);
        System.out.println("Страниц: " + book2.pages);
        System.out.println("Цена: " + book2.estimatePrice() + " руб.");
        if (book2.isBig()) {
            System.out.println("Это большая книга.");
        } else {
            System.out.println("Это небольшая книга.");
        }
        if (book2.matches(searchWord)) {
            System.out.println("В описании этой книги есть слово '" + searchWord + "'.");
        } else {
            System.out.println("В описании этой книги нет слова '" + searchWord + "'.");
        }
        System.out.println("------------------------------------------------------------------");

        System.out.println("Название книги: " + book3.title);
        System.out.println("Автор: " + book3.author.name + " " + book3.author.surname);
        System.out.println("Год издания: " + book3.releaseYear);
        System.out.println("Страниц: " + book3.pages);
        System.out.println("Цена: " + book3.estimatePrice() + " руб.");
        if (book3.isBig()) {
            System.out.println("Это большая книга.");
        } else {
            System.out.println("Это небольшая книга.");
        }
        if (book3.matches(searchWord)) {
            System.out.println("В описании этой книги есть слово '" + searchWord + "'.");
        } else {
            System.out.println("В описании этой книги нет слова '" + searchWord + "'.");
        }
    }
}
