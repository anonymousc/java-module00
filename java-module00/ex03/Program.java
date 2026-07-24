import java.util.*;

public class Program
{
    private static Scanner a;
    private static int a1 = 0, len = 1;

    private static boolean checkWeekProgress(int data)
    {
        int i = 0;
        int min = 10;
        for (; data != 0; data /= 10)
        {
            if(min > (data % 10))
            {
                min = (data % 10);
                if(min < 1)
                {
                    System.err.println("Cannot use 0 as a day progress");
                    return false;
                }
            }
            i++;
        }
        storeData(min);
        if (i != 5)
        {
            return false;
        }
        return true;
       
    }
    private static boolean WeekGetter(String data, int i)
    {
        String Weeks;
        if ("".equals(data))
        {
            a.close();
            showGraph();
            System.exit(0);
        }
        Weeks = "Week " + (i);
        if (Weeks.equals(data) == true)
        {
            if(checkWeekProgress(collectAndReleaseDate()) == false)
            {
                return false;
            }
            return true;
        }
        return false;
    }
    private static void storeData(int min)
    {
        a1 = (a1 * 10) + min;
        len++;
    }
    private static String collectAndReleaseWeek()
    {
        System.out.print("-> ");
        a = new Scanner(System.in);
        String data = a.nextLine();
        if ("42".equals(data))
            return "";
        return data;
    }    
    private static int collectAndReleaseDate() 
    {
        a = new Scanner(System.in);
        System.out.print("-> ");
        int data = 0, i = 0, check = 0;
        while (i < 5)
        {
            if ((check = a.nextInt()) == 42)
            {
                a.close();
                System.exit(0);
            }
            data = (data * 10) + check;
            i++;
        }
        return data;
    }
    private static int getDataInputWeek()
    {
        int i = 1;
        while(i < 18)
        {
            if(WeekGetter(collectAndReleaseWeek(), i) == false)
            {
                return -1;
            }
            i++;
        }
        return 0;
    }
    private static int Square(int num,int sqr)
    {
        while(sqr != 1)
        {
            num *= num;
            sqr--;
        }
        return num;
    }
    private static void printWeeklyProgress(int progress, int Week)
    {
        System.out.print("Week " + Week + " ");
        while (progress != 0)
        {
            System.out.print("=");   
            progress--;
        }
        System.out.println(">");

    }
    private static void showGraph()
    {
        int i = Square(10, len - 2), j = 0;
        while (i != 0)
        {
            int progress = a1 / i % 10;
            if(progress != 0)
            {
                j++;
                printWeeklyProgress(progress, j);
            }
            i /= 10;
        }
    }
    public static void main(String[] str)
    {
        if(getDataInputWeek() == -1)
        {
            System.err.println("Illegal Argument");
            System.exit(-1);
        }
    }
}