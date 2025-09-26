import java.util.ArrayList;

public class basics {
    public static void main (String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        ArrayList<String>list1=new ArrayList<>();
        ArrayList<Boolean>list2=new ArrayList<>();

        // Add element
        list.add(1);
        list.add(2);
        list.add(3); 
        list.add(4);
        list.add(5);
        list.add(6);



        System.out.println(list);
        System.out.println(list.size());//size of arraylist

        //get element

        int element = list.get(0);
        System.out.println(element);
        

        //Delete element

        list.remove(2);
        System.out.println(list);


        //set element
        list.set(0, 10);
        System.out.println(list);

        //contains element
        boolean contains = list.contains(10);
        System.out.println("List contains 10: " + contains);
        Boolean contains2 = list.contains(100);
        System.out.println("List contains 100: " + contains2);

    }
    
}
