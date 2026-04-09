package workshop6;
import java.util.*;
public class t14{
public static void main(String[] args){
ArrayList<Integer> a=new ArrayList<>(Arrays.asList(1,2,3,4,5));
int i=Collections.binarySearch(a,3);
System.out.println(i);
}}