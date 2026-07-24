import java.util.*;

class Program
{
    static void PrintHistogram(int[] Ints, char[] Chars, int size)
    {
        int n = size  > 10 ? 10 : size;
        int max = Ints[0];
        int[] heights = new int[n];
        for (int i = 0; i < n; i++)
        {
            heights[i] = Ints[i] * 10 / max;
        }
        for (int row = 10; row >= 0; row--)
        {
            for (int i = 0; i < n; i++)
            {
                if (heights[i] > row)
                    System.out.print("#  ");
                else if (heights[i] == row)
                    System.out.print(Ints[i] + "  ");
                else
                    System.out.print("   ");
            }
            System.out.println();
        }
    
        for (int i = 0; i < n; i++)
        {
            System.out.print(Chars[i] + "  ");
        }
        System.out.println();
    }
    static void Sort(int[] Ints, char[] Chars, int size)
    {   
        for (int pass = 0; pass < size - 1; pass++)
        {
            for (int idx = 1; idx < size; idx++)
            {
                boolean shouldSwap = Ints[idx - 1] < Ints[idx] ||
                    (Ints[idx - 1] == Ints[idx] && Chars[idx - 1] > Chars[idx]);
                if (shouldSwap)
                {
                    int tmpi = Ints[idx - 1];
                    Ints[idx - 1] = Ints[idx];
                    Ints[idx] = tmpi;
                    char tmpc = Chars[idx - 1];
                    Chars[idx - 1] = Chars[idx];
                    Chars[idx] = tmpc;
                }
            }
        }
        PrintHistogram(Ints, Chars, size);
    }
    static void StoreSortPrint(int[] data)
    {
        int j = 0,s = 0;
        char[] StoreChars = new char[65536];
        int[] StoreNums = new int[65536];
        for (int i : data)
        {
            if(i > 1)
            {
                StoreChars[s] = (char )j;
                StoreNums[s] = i;
                s++;
            }
            j++;
        }
        Sort(StoreNums, StoreChars, s);
    }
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
        StoreSortPrint(Restate(loadAndParseInput()));
    }
}