package workshop6;
import java.util.*;
public class t11{
public static void main(String[] args){
HashMap<String,String> m=new HashMap<>();
m.put("Nepal","Kathmandu");
m.put("India","Delhi");
m.put("USA","Washington");
m.put("Japan","Tokyo");
m.put("UK","London");

for(String k:m.keySet())
System.out.println(k+" "+m.get(k));
}}