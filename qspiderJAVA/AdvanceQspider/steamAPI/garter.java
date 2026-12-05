package qspiderJAVA.AdvanceQspider.steamAPI;

import java.util.Arrays;
import java.util.List;

public class garter {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(50, 120, 80, 150, 90, 200);

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) > 100) {
                list.set(i, 100);
            }
        }

        System.out.println(list);
    }
}