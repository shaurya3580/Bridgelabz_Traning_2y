package Logic_Building;
import java.util.Arrays;
import java.util.ArrayList;
public class Learning_ArrayList {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0,3);
        list.add(1,6);
        list.add(2,9);
        list.add(3,100);
        list.add(4,13);
        System.out.println(list);
int [] arr = new int[5];
       for(int i=1;i<arr.length;i++){
           arr[i] = list.get(i);
       }
        System.out.println("We have converted the ArrayList into Array:- ");
        System.out.println(Arrays.toString(arr));
    }

}
