public class Question5 {
    public static void main(String[] arg) {

        int result1 = square(add(multiply(3, 4), multiply(5, 7)));
        int result2 = add(square(add(4, 7)), square(add(8, 3)));

        System.out.println("(3 * 4 + 5 * 7)^2 = " + result1);
        System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + result2);

    }

    public static int add(int x, int y) {
        return x + y;
    }

    public static int multiply(int x, int y) {
        return x * y;
    }

    public static int square(int x) {
        return x * x;
    }

}