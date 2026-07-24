
public  class Program
{
    private static int Prog(int a)
    {
        int res = (a % 10)
                + (a / 10 % 10)
                + (a / 100 % 10)
                + (a / 1000 % 10)
                + (a / 10000 % 10)
                + (a / 100000 % 10);
        return res;
    }
    public static void main(String[] args)
    {
        System.out.println(Prog(479598));
    }
}
