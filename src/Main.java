import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        while(t-->0){
            int a=in.nextInt();
            int b=in.nextInt();
            int c=in.nextInt();

            int AddTheFirstTwoNumbers=a+b;
            if(AddTheFirstTwoNumbers==c){
                System.out.println("+");
            }
            else{
                System.out.println("-");
            }
        }
    }
}