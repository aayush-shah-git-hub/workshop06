package workshop6;
import java.util.*;
public class t6
{
public static void main(String[] args)
{
String str="Hello World";
Stack<String> s=new Stack<>();
for(String w:str.split(" ")) s.push(w);
while(!s.isEmpty()) System.out.print(s.pop()+" ");
}
}