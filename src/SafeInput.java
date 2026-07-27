import java.util.Scanner;

public class SafeInput
{
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int retVal = 0;
        String trash;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Invalid input, please enter an integer.");
            }
        } while (!done);

        return retVal;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0.0;
        String trash;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Invalid input, please enter a double.");
            }
        } while (!done);

        return retVal;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        String trash;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine();

                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Value out of range, please try again.");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Invalid input, please enter an integer.");
            }
        } while (!done);

        return retVal;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0.0;
        String trash;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();

                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Value out of range, please try again.");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("Invalid input, please enter a double.");
            }
        } while (!done);

        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String retString = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            retString = pipe.nextLine();

            if (retString.equalsIgnoreCase("Y") || retString.equalsIgnoreCase("N"))
            {
                done = true;
            }
            else
            {
                System.out.println("Invalid input, please enter Y or N.");
            }
        } while (!done);

        return retString.equalsIgnoreCase("Y");
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retString = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

            if (retString.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("Invalid input, please match the pattern: " + regEx);
            }
        } while (!done);

        return retString;
    }

    public static void prettyHeader(String msg)
    {
        int width = 60;
        int endStars = 3;
        int innerWidth = width - (endStars * 2);
        int leftSpace = (innerWidth - msg.length()) / 2;
        int rightSpace = innerWidth - msg.length() - leftSpace;

        for (int i = 0; i < width; i += 1)
        {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 0; i < endStars; i += 1)
        {
            System.out.print("*");
        }

        for (int i = 0; i < leftSpace; i += 1)
        {
            System.out.print(" ");
        }

        System.out.print(msg);

        for (int i = 0; i < rightSpace; i += 1)
        {
            System.out.print(" ");
        }

        for (int i = 0; i < endStars; i += 1)
        {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 0; i < width; i += 1)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}