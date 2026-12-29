package exercise2;


public class DniCalculation {

    private static final String DNILETTER = "TRWAGMYFPDXBNJZSQVHLCKE";

    public char calculateLetter(int dniNumber) {

        int position = dniNumber % 23;

        return DNILETTER.charAt(position);
    }
}
