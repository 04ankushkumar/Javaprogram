import java.util.Scanner;
public class cube {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number num:");
        int num=sc.nextInt();
        int cube=num*num*num;
        System.out.print("Cube is :"+cube);
    }
}
