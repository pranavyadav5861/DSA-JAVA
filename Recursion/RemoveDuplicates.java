package Recursion;

public class RemoveDuplicates {
    public static void RemoveDuplicates(String str,int idx, StringBuilder newString,boolean map[]){
        if(idx== str.length()){
            System.out.println(newString);
            return;
        }
        char currentchar=str.charAt(idx);
        if(map[currentchar-'a']==true){
            // character already present
            RemoveDuplicates(str, idx + 1, newString, map);
        }else{
            map[currentchar-'a']=true;
            RemoveDuplicates(str,idx+1,newString.append(currentchar),map);

        }
    }
    public static void main(String[] args) {
        String str = "aabbcdddec";
        boolean map[] = new boolean[26]; // assuming lowercase letters a-z
        RemoveDuplicates(str, 0, new StringBuilder(""), map);
    }
    
}
