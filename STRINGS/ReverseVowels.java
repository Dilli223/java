public class ReverseVowels{
    public static String Reversevowels(String s){
        String Vowels="aeiouAEIOU";
        char[] arr=s.toCharArray();
        int i=0,j=arr.length-1;
        while(i<j){
            while(i<j&& Vowels.indexOf(arr[i])==-1) i++;
            while(i<j&& Vowels.indexOf(arr[i])==-1) j--;
        char temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

        i++;
        j--;
        }
        return new String(arr);
    }

    public static void main(String[] args){
        System.out.println(Reversevowels("Hello"));

    }
}