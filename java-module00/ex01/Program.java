
import java.util.*;

public class Program
{
    private static boolean flag = true;

    static double Sqrt(int a)
    {
        double data = 0.5 * a;
        double iter1 = 0.01;
        while (true) 
        {
            double next = 0.5 * (data + (a / data));
            double diff = next - data;
            if (diff < 0)
                diff = -diff;
            if (diff < iter1)
                break;
            data = next;
        }
        return data;
    }
    static int proccessPrime(int a)
    {
        int arr = 0;
        int i = 2;
        for (; i < Sqrt(a) ; i++)
        {
            arr = 0;
            if ((a % i) == 0)
            {
                flag = false;
                break;
            }
        }
        arr = i - 1;
        return arr;
    }
    static boolean Parse(int Input)
    {
        if(Input <= 1)
            return false;
        return true;
    }
    static int loadAndParseInput()
    {
        System.out.print("-> ");
        Scanner a = new Scanner(System.in);
        int Input = a.nextInt();
        if(Parse(Input) == false)
        {
            System.err.print("IllegalArgument");
            a.close();
            return -1;
        }
        int arr = proccessPrime(Input);
        System.out.println(flag + " " + arr);
        a.close();
        return 0;
    }
    public static void main(String[] arr)
    {
        System.exit(loadAndParseInput()); 
    }
}