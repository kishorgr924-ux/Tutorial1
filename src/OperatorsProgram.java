class Operators {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        System.out.println("Greater Than: " + (a > b));
        System.out.println("Less Than: " + (a < b));
        System.out.println("Equal To: " + (a == b));
        System.out.println("Not Equal To: " + (a != b));

        System.out.println("Logical AND: " + (a > b && b > 0));
        System.out.println("Logical OR: " + (a < b || b > 0));
        System.out.println("Logical NOT: " + !(a > b));
    }
}