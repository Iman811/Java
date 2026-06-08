import java.util.*;
public class qs6 {
    public static void main(String h[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number whose fectorial you want:  ");
        int n=sc.nextInt();
        int fac=1;
        for(int i =1; i<=n;i++){
            if(i<=n){
                fac=fac*i;
                
            }
           
        }
        System.out.println(fac); 
        sc.close();
    }
}
