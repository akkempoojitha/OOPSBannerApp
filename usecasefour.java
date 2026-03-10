public class usecasefour {

    public static void main(String[] args) {

        // Row 1 - Top of each letter: O, O, P, S
        System.out.println(String.join("", " **** ", " **** ", " **** ", " **** "));

        // Row 2 - Upper body of each letter: O, O, P, S
        System.out.println(String.join("", "*    *", "*    *", "*    *", "*     "));

        // Row 3 - Middle of each letter: O, O, P, S
        System.out.println(String.join("", "*    *", "*    *", " **** ", " **** "));

        // Row 4 - Lower body of each letter: O, O, P, S
        System.out.println(String.join("", "*    *", "*    *", "*     ", "     *"));

        // Row 5 - Bottom of each letter: O, O, P, S
        System.out.println(String.join("", " **** ", " **** ", "*     ", " **** "));

    }
}
