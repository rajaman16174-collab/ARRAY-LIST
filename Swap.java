import java.util.ArrayList;
public class Swap {
    public static void swap(ArrayList<Integer> list , int indx1,int indx2){
        int temp = list.get(indx2);
         list.set(1,temp);
         list.set(2,list.get(indx1));



    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int indx1 = 1;
        int indx2 = 2;
        list.add(0);
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);
        swap(list, indx1, indx2);
        System.out.println(list);
        
        
}
}
