package String;

public class LongestWord {
    public static String LongestWord(String sentence){
        String wourd[]=sentence.split(" ");
        String logest="";
        for(int i=0;i<wourd.length;i++){
          
            if(wourd[i].length()>logest.length());
            logest=wourd[i];
        }
        return  logest; 
    }
    public static void main(String[] args) {
        String str="I love Progrmming";
        System.out.println("longest would :"+LongestWord(str));
    }
    
}

