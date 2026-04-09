package workshop6;
import java.util.*;
public class t13{
public static void main(String[] args){
ArrayList<String> c=new ArrayList<>(Arrays.asList("Red","Blue","Green"));
Collections.sort(c);
System.out.println(c);
Collections.sort(c,Collections.reverseOrder());
System.out.println(c);
}}