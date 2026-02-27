package org.example;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main(String[] args)
    {
            for (int i = 0; i <= 5; i++)
            System.out.println("Hello World!");
            double ans=new maths().addition();
            System.out.println(ans);
    }
}
class maths{
     float addition()
    {
        double a=10.5,b=20,c;
        c=a+b;

        return (float)c;

    }
}
