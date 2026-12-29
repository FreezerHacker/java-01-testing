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

}