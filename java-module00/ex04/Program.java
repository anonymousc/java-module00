import java.util.*;

class Program
{
    static int[] Restate(String data)
    {
        char[] New = data.toCharArray();
        int[] DirectA = new int[65536];
        for(int i = 0; i < data.length(); i++)
        {
            DirectA[New[i]]++;
        }
        return DirectA;
    }
    static String loadAndParseInput()
    {

        Scanner a = new Scanner(System.in);
        System.out.print("-> ");
        String b = a.nextLine();
        a.close();
        return b;
    }
    public static void main(String[] str)
    {
        int [] state = Restate(loadAndParseInput());
    }
}