import java.util.*;
import java.lang.System;
public class Program {
   
    static boolean IsAlpha(char In)
    {
        return (In >= 'a' && In <= 'z' || In >= 'A' && In <= 'Z');
    }
    static boolean IsValid(char[] Array, int length)
    {
        for(int i = 0 ; i < length; i++)
        {
            if(IsAlpha(Array[i]) == false)
            {
                return false;
            }
        }
        return true;
    }
    static char[][] LoadStudent()
    {
        char[][] Students = new char[10][];
        String Input;
        Scanner shallow = GetInput();
        int i = 0;
        while(true)
        {
            if(i == 10)
            {
                System.out.print("Reached Maximum Students");
                break;   
            }
            System.out.print("-> ");
            Input = shallow.nextLine();
            if(Input.equals(".") == true)
            {
                break;
            }
            if(
                IsValid(Students[i] = Input.toCharArray(), Input.length()) == false ||
                 Input.length() > 10 || 
                 Input.length() == 0 //||
                //  CheckDup(Students, Students[i], i) == true
                )
            {
                Students[0] = null;
                break;
            }
            i++;
        }
        // Students[i] = null;
        return Students;
    }
    static boolean CheckInput(char[] Array, int length)
    {
        String[] Days = {"MO", "TU","WE", "TH", "FR", "SA", "SU"};
        if ((Array[0] >= '1' && Array[0] <= '6') && (Array[1] == ' '))
        {
            String day = "" + Array[2] + Array[3];     
            for(int i = 0; i < 7; i++)
            {
                if(Days[i].equals(day))
                {
                    return true;
                }
                
            }
        }
        return false;
    }
    static boolean CheckDup(char[][] PrevData ,char[] current, int state)
    {
        if(state >= 1)
        {
            for (int i = 0,j = 0; i < state && PrevData[i][j] == current[j]; i++, j++)
            {
                    if(current[j] == '\0')
                        return false;
            }
            return true;
        }
        return false;
    }
    static char[][] LoadTimeWeek()
    {
        int i = 0;
        char[][] TiAnWe = new char[10][];
        String Input;
        Scanner shallow = GetInput();
        while(true)
        {
            if(i == 10)
            {
                System.out.print("Reached Maximum possible classes");
                break;
            }
            System.out.print("-> ");
            Input = shallow.nextLine();
            if(Input.equals(".") == true)
            {
                break;
            }
            if
/*---> */    (
                Input.length() != 4 || 
                CheckInput(TiAnWe[i] = Input.toCharArray(), Input.length()) == false ||
                CheckDup(TiAnWe, TiAnWe[i], i) == true
/*---> */    )
            {
                TiAnWe[0] = null;
                break;
            }
            i++;
        }
        return TiAnWe;
    }
    static boolean CheckStudentAttendence(char[][] Students, char[] attendence)
    {
        char[] temp = new char[10];
        int i = 0;
        boolean flag = true;
        for (; Students[i] != null; i++)
        {
            System.out.println(i);
            temp = attendence;
            temp[Students[i].length] = '\0';
            if(temp.equals(Students[i]) == true)
            {
                flag = false;
                break;
            }
        }
        if(Students[i - 1].length > attendence.length)
            flag = false;
        return flag;
    }
    static char[][] LoadAttendance(char[][] Students, int[][] MonthArr)
    {
        int i = 0;
        char[][] attendence = new char[10][];
        String Input;
        Scanner shallow = GetInput();
        while (true) 
        {
            if(i == 10)
            {
                System.out.print("Reached Maximum possible classes");
                break;
            }
            System.out.print("-> ");
            Input = shallow.nextLine();
            if(Input.equals(".") == true)
            {
                break;
            }
            if(CheckStudentAttendence(Students, attendence[i] = Input.toCharArray()) == false)
            {
                attendence[0] = null;
                break;
            }
            i++;
        }
        shallow.close();
        return attendence;
    }
    static Scanner GetInput()
    {
        Scanner a = new Scanner(System.in);
        return a;
    }
    static void AssignDataSep(int[][] MonthArr)
    {
        for(int i = 0 ; i < 7; i++)
        {
            for (int j = 0,Calendar = i; j < 5; j++) 
            {
                if(Calendar < 31)
                    MonthArr[i][j] = Calendar;
                Calendar += 7;
            }
        }
    }

    static final void SingleInstance()
    {
        int[][] MonthArr = new int[7][5];
        AssignDataSep(MonthArr);
        // Student milestone
        char[][] Students = LoadStudent();
        if(Students[0] == null)
        {
            return ;
        }
        // //TimeWeekday milestone
        // char[][] TimeAndWeekDay = LoadTimeWeek();
        // if(TimeAndWeekDay[0] == null)
        // {
        //     return ;
        // }
        //attendence milestone
        char[][] SchedStud = LoadAttendance(Students, MonthArr);
        if(SchedStud[0] == null)
        {
            return ;
        }
        //arranging all
    }
    public static void main(String[] str)
    {
        SingleInstance();
    }
}