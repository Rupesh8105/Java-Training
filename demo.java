import java.io.*;
class demo
{
    public static void main (String args[])throws Exception
    {
        int j,i;
        loop1: for(i=1;i<10;i++)
        {
            System.out.println("");
            if(i>=10)
            {
                break;

            }
            for(j=1;j<10;j++)
            {System.out.println("$");
                if(i==j)
                {
                    Continue loop1;
                }
            }
        }
        System.out.println("end of program");
    }
}

