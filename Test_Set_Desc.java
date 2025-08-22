
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Test_Set_Desc implements Comparator<Integer> {

    //@Override
    public int compareTo(Integer o, Integer o1) {
        if (o < o1) {
            return 11;
        } else if (o > o1) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Set<Integer> l = new TreeSet<>(new Test());
        l.add(101);
        l.add(10);
        l.add(1053);
        l.add(100);
        System.out.println(l);
    }

}
