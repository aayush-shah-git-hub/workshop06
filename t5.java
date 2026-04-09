package workshop6;
	
import java.util.*;
public class t5 {
	public static void main(String[] args){
	Stack<String> s=new Stack<>();
	s.push("Read"); s.push("Write"); s.push("Code");
	s.pop();
	s.push("Debug"); s.push("Test");
	System.out.println(s.peek());
	System.out.println(s);
	}}

