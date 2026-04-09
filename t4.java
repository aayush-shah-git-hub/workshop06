package workshop6;
import java.util.*;
public class t4{
public static void main(String[] args){
LinkedList<String> c=new LinkedList<>();
c.add("Red"); c.add("Blue"); c.add("Green"); c.add("Black"); c.add("White");
for(String x:c) System.out.print(x+" ");
System.out.println("\n"+c.contains("Red"));
Collections.shuffle(c);
System.out.println(c);
Collections.sort(c);
System.out.println(c);
}}
 


