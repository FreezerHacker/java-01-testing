# Level 1 - Testing with JUnit

Unit testing exercises wi# Level 1 - Testing with JUnit

Unit testing exercises with JUnit, AssertJ and Maven.

## Exercise 1 - Library

`Library` class that manages a list of books (titles):

- Add books, also in a specific position
- Get a book by its position
- Remove a book by its title
- Return a copy of the list sorted alphabetically
- Duplicate titles are not allowed

The tests are in `LibraryTest` and were written following TDD.

## How to run the tests

Open the project in IntelliJ, right click on `src/test/java` → Run 'All Tests'.h JUnit, AssertJ and Maven.

## Exercise 2 - DNI letter

`DniCalculation` class that calculates the letter of a DNI from its number.

- Uses the remainder of the number divided by 23 to get the letter
- Throws an `IllegalArgumentException` if the number is negative or bigger than 8 digits

The tests are in `DniTest`. It uses a parameterized test with `@CsvSource` to check 11 DNI numbers, and two more tests for the invalid numbers.

## Exercise 3 - Exception control

`ArrayInexistentPosition` class with a method that tries to access a position that doesn't exist in an array, so it throws an `ArrayIndexOutOfBoundsException`.

The test in `ArrayInexistentPositionTest` checks that the exception is thrown.