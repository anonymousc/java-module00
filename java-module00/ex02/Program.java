import java.util.Scanner;

public class Program 
{
    static int Results = 0;
    private static boolean isPrime(int Num)
    {
        int i = 2;
        while(++i < Num)
        {
            if((Num % i) == 0)
                return true;
        }
        return false;   
    }
    private static void calculateAndCheckIfPrime(int Val)
    {
        int counter = 0;
        for (; Val != 0  ;Val /= 10)
            counter += (Val % 10);
        if (isPrime(counter) == false) 
            Results++;
    }
    public static void main(String[] str)
    {
        Scanner a = new Scanner(System.in);
        int input = 0;
        while (true)
        {
            System.out.print("-> ");
            input = a.nextInt();
            if (input == 42)
                break;
            calculateAndCheckIfPrime(input);
        }    
        System.out.println("\sCount of coffee-request : " + Results);
        a.close();
    }
}



