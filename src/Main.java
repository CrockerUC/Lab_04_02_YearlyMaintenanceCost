public class Main
{
    public static void main(String[] args)
    {
        double spring = 450.00;
        double summer = 475.00;
        double fall = 425.00;
        double winter = 400.00;

        double total = spring + summer + fall + winter;

        System.out.println("Spring maintenance cost: $" + spring);
        System.out.println("Summer maintenance cost: $" + summer);
        System.out.println("Fall maintenance cost: $" + fall);
        System.out.println("Winter maintenance cost: $" + winter + "\n");
        System.out.println("Total maintenance cost: $" + total);
    }
}