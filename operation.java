import java.util.ArrayList;
public class operation{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        //Add operation
        list.add(1);
        list.add(5);
        list.add(3);
        list.add(0);
        list.add(1);
        list.add(6);
        // System.out.println(list);
        // list.add(1,9);
        // System.out.println(list);
        // list.add(1,9);
        // System.out.println(list);
        // //remove operation
        // list.remove(1);
        // System.out.println(list);
        // int element = list.get(4);
        // System.out.println(element);
        // list.set(3,3);
        // System.out.println(list);
        // System.out.println(list.size());
        // for(int i = 0;i <list.size();i++ ){
        //     System.out.print(list.get(i) +" ");
        // }
        // System.out.println();

        //Reverse of an arry
        for(int i = list.size()-1;i>=0;i--){
            System.out.print(list.get(i) +" ");
        }
        System.out.println();
    }
}