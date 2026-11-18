package Collection;

import java.util.ArrayList;

public class arrayList1 {
    static void main() {
        ArrayList<Integer> list=new ArrayList<>();
        //add elements
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println("After add: "+list);
        //get element: printing element from requested index
        System.out.println("Printing element from requested index: "+list.get(2));
        //set: set value of ele for requested index
        list.set(2,4);//This will change index 2=4
        System.out.println("After set: "+list);
        //remove
        list.remove(1);//Remove ele from requested index
        System.out.println("After remove: "+ list);
        //size: Get size of ArrayList
        System.out.println("Number of elements: "+list.size());//It's like length function for array
    }
}
