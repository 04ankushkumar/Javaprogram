import java.util.Scanner;
public class percentage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first s1:");
        int s1= sc.nextInt();
        System.out.print("Enter second s2:");
        int s2= sc.nextInt();
        System.out.print("Enter third s3:");
        int s3= sc.nextInt();
        System.out.print("Enter fourth s4:");
        int s4= sc.nextInt();
        System.out.print("Enter fifth s5:");
        int s5=sc.nextInt();
        int total=s1+s2+s3+s4+s5;
        double percentage=(total/500.0)*100;
        System.out.print("percentage of five subject is:"+percentage);
    }
}
