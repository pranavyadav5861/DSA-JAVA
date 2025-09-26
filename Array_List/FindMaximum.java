import java.util.ArrayList;
public class FindMaximum {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(5);
        list.add(30);
        list.add(15);

      int max=Integer.MIN_VALUE;

      for(int i=0;i<list.size();i++){
        if(max<list.get(i)){
            max=list.get(i);
        }
      }
        System.out.println("Maximum value in the list is: " + max);


        
    }
    
}
