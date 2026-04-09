package workshop6;
import java.util.*;
public class t7{
public static void main(String[] args){
ArrayDeque<String> q=new ArrayDeque<>();
q.add("Document1");
q.add("Document2"); 
q.add("Document3");
q.remove();
q.add("Document4");
q.add("Document5");
System.out.println(q.peek());
System.out.println(q);
}}