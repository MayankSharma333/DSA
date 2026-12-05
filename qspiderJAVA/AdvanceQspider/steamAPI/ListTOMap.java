package qspiderJAVA.AdvanceQspider.steamAPI;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListTOMap {
    public static void main(String[] args) {

        List<String> li= List.of("java","job","python","C++","html","ruby");
       // print all
        li.stream().filter(s->s.startsWith("j")).forEach(x->System.out.println(x));
        Map<String,Integer> map=li.stream().collect(Collectors.toMap(s->s,s->s.length()));
        System.out.println(map);
    }
}
