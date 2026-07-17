
public  class Program
{
    public static int Prog(int a)
    {
        int res = 0;
        while(a != 0)
        {
            res += (a % 10);
            a /= 10;
        }
        return res;
    }
    public static void main(String[] args)
    {
        System.out.println(Prog(479598));
    }
}
