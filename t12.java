package workshop6;
import java.util.*;
public class t12{
public static void main(String[] args){
ArrayList<Integer> a=new ArrayList<>(Arrays.asList(5,2,1,4,3));
Collections.sort(a);
System.out.println(a);
Collections.sort(a,Collections.reverseOrder());
System.out.println(a);
}}