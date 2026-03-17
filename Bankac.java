import java.util.Scanner;

class bankac
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int bal = 20000;
        int ch;

        do
        {
            System.out.println("\nMenu");
            System.out.println("1: check balance");
            System.out.println("2: withdraw");
            System.out.println("3: deposit");
            System.out.println("4: exit");
            System.out.print("Enter choice: ");

            ch = sc.nextInt();

            switch (ch)
            {
                case 1:
                    System.out.println("Balance is: " + bal);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    int w = sc.nextInt();
                    if (w > bal)
                        System.out.println("Not sufficient balance");
                    else
                        bal -= w;
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    int d = sc.nextInt();
                    bal += d;
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
        while (ch != 4);
    }
}