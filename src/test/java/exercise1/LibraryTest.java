package exercise1;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
class LibraryTest {

    @Test
    public void testLibraryNotnull() {

        Library library = new Library();
        var books = library.getBooks();
        assertThat(books).isNotNull();

    }

    @Test
    public void collectionSize() {

        Library library = new Library();
        var books = library.getBooks();
        library.addBook("joselito");
        library.addBook("manolito");
        library.addBook("pepito");

        assertThat(books).hasSize(3);

    }

    @Test
    public void positionIsCorrect() {

        Library library = new Library();
        var books = library.getBooks();
        library.addBook("joselito");
        library.addBook("manolito");
        library.addBook("pepito");

        assertThat(books).containsExactly("joselito", "manolito", "pepito");

    }

}