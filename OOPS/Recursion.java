public class Recursion{
    public static void main(String[] args){
       natPrint(1);
    }
    public static void natPrint(int n){
        if(n==10){
            System.out.println(10);
        }
        else{
            System.out.println(n);
            natPrint(n+1);
        }
      
    }
}