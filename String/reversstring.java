package String;

public class reversstring {
    public static String reversstring(String str){
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
             char ch=str.charAt(i);
            rev+=str.charAt(i);

        }
         return rev;

    }
     public static void main(String[] args) {
        String input = "Hello World";
        System.out.println("reversstring:"+reversstring(input));
     }
}
