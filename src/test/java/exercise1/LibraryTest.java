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

    @Test
    public void getBookByPosition() {

        Library library = new Library();
        library.addBook("joselito");
        library.addBook("manolito");
        library.addBook("pepito");

        assertThat(library.getBook(1)).isEqualTo("manolito");

    }

    @Test
    public void addBookInPosition() {

        Library library = new Library();
        library.addBook("joselito");
        library.addBook("pepito");
        library.addBookInPosition(1, "manolito");

        assertThat(library.getBooks()).containsExactly("joselito", "manolito", "pepito");

    }

    @Test
    public void removeBookReducesSize() {

        Library library = new Library();
        library.addBook("joselito");
        library.addBook("manolito");
        library.removeBook("joselito");

        assertThat(library.getBooks()).hasSize(1);

    }

    @Test
    public void sortedBooksDoesNotChangeOriginal() {

        Library library = new Library();
        library.addBook("pepito");
        library.addBook("joselito");
        library.addBook("manolito");

        var sortedBooks = library.getSortedBooks();

        assertThat(sortedBooks).containsExactly("joselito", "manolito", "pepito");
        assertThat(library.getBooks()).containsExactly("pepito", "joselito", "manolito");

    }

    @Test
    public void noDuplicateTitles() {

        Library library = new Library();
        library.addBook("joselito");
        library.addBook("joselito");

        assertThat(library.getBooks()).hasSize(1);

    }


}