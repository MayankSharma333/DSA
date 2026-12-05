package qspiderJAVA.AdvanceQspider.steamAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class maximumELE {
    public static void main(String[] args) {

        List<Integer> li =new ArrayList<Integer>();
        li.add(10);
        li.add(22);
        li.add(13);
        li.add(15);
        li.add(32);
        li.add(52);
        li.add(11);
        li.add(12);

        //1st maximum
       int max=li.stream().sorted(Comparator.reverseOrder()).findFirst().get();
        System.out.println(max);

        //second maximum
        int sec=li.stream().sorted(Comparator.reverseOrder()).distinct().skip(3).findFirst().get();
        System.out.println(sec);

        // top 3 element
        List<Integer> t3=li.stream().sorted(Comparator.reverseOrder()).distinct().limit(3).toList();
        System.out.println(t3);
    }
}

