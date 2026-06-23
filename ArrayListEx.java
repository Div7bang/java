import java.util.*;

public class ArrayListEx {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(10);
        Scanner sc=new Scanner(System.in);
        // list.add(67);
        // list.add(45);
        // list.add(788);
        // list.add(122);

        // System.out.println(list.contains(689));
        // System.out.println(list);
        // list.remove(2);
        // list.set(0, 99);
        // System.out.println(list);

        for(int i=0;i<5;i++){
            list.add(sc.nextInt());
        }
        for(int i=0;i<5;i++){
            System.out.println(list.get(i)); //pass index here,list[index] wont work here
        }
        System.out.println(list);
    }
}
