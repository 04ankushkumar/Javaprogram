import java.util.Scanner;
public class largestoftwo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b= sc.nextInt();
        if(a>b){
            System.out.print("a is largest");
        }else if(b>a){
            System.out.print("b is largest");
        }else{
            System.out.print("both are equal");
        }
    }
}
