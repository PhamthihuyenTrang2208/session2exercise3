
import java.util.Scanner;
public class session2exercise3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true){
        System.out.println("Nhập vào một nguyên: ");
       int number = sc.nextInt();
        if(number==0|| number<0){System.out.println("Số nhập vào không hợp lệ");}
        else {int sum =0;
            for(int i=1;i<=number;i++){
               sum=sum+i;
            }
        System.out.printf("Tổng các số từ 1 đến %d là:%d%n",number,sum);}
    }
}}