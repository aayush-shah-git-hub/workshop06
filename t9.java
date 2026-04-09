package workshop6;
import java.util.*;
public class t9{
public static void main(String[] args){
HashSet<String> s1=new HashSet<>(Arrays.asList("Dog","Cat","Elephant","Lion"));
HashSet<String> s2=new HashSet<>(Arrays.asList("Cat","Giraffe","Dog","Monkey"));

HashSet<String> u=new HashSet<>(s1); u.addAll(s2);
HashSet<String> i=new HashSet<>(s1); i.retainAll(s2);
HashSet<String> d=new HashSet<>(s1); d.removeAll(s2);

System.out.println(u);
System.out.println(i);
System.out.println(d);
}}