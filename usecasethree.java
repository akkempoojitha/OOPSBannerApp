public class usecasethree {

    public static void main(String[] args) {

        // Row 1 - Top of O, O, P, S
        System.out.println(String.join(" ", " *** ", " *** ", "****  ", " *** "));

        // Row 2 - Upper middle of O, O, P, S
        System.out.println(String.join(" ", "*   *", "*   *", "*   * ", "*    "));

        // Row 3 - Middle of O, O, P, S
        System.out.println(String.join(" ", "*   *", "*   *", "****  ", " *** "));

        // Row 4 - Lower middle of O, O, P, S
        System.out.println(String.join(" ", "*   *", "*   *", "*     ", "    *"));

        // Row 5 - Bottom of O, O, P, S
        System.out.println(String.join(" ", " *** ", " *** ", "*     ", " *** "));

    }
}
