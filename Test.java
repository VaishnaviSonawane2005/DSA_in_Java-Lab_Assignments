import java.util.Scanner;
class Test
{
    public static void main(String[] args)
    {
        System.out.println("Enter the number:");
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println(num);
        obj.close();
    }
}