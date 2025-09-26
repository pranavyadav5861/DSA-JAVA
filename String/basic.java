package String;
import java.util.*;

import javax.print.DocFlavor.STRING;
public class basic {
    public static void printletter(String str){

        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }

    }
    public static void main(String[] args) {
// input
        // Scanner sc=new Scanner(System.in);
        // String name;
        // System.out.println("Enter the Name:");
        //  name=sc.nextLine();
        // System.out.println(name);
        

        // length

        // String Name="pranav";
        // System.out.println(Name.length());

        // // concatenate


        String fristName="Pranav";
        String lastName="yadav";
        String fullName=fristName+" "+lastName;
        System.out.println(fullName);

printletter(fullName);
    }
    
}
