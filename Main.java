import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int A[]=new int[n];
        int cA=0;
        int max =0;
        int r=0;

        for(int x=1;x<n;x++)
        {
            int c=0;
            for(int y=1;y<=x;y++)
            {
                if (x % y == 0)
                    c++;
            }
            if(c==2)
                A[cA++]=x;

        }//end of for
        for(int x=0;x<cA-1;x++)
        {
            r = A[x + 1] - A[x];
            if (r > max)
                max = r;
        }

        System.out.println(max);

















    }//end of main
}//end of class