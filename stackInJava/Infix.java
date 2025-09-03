package stackInJava;

import java.util.*;

public class Infix{
    public static void main(String[] args) {
        String str="5+6-(2*4)+9/3*2";  //work for single digit
        Stack<Integer>val=new Stack<>();
        Stack<Character> op=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            int ascii=(int)ch;
            if(ascii>=48 && ascii<=57) val.push(ascii-48);
            else if(op.size()==0 || ch=='(' || op.peek()=='('){     //op stack er age "(" takle dow
                op.push(ch);
            } 
            else if(ch==')'){  //Brck er kaj koro
                while (op.peek()!='(') {
                    int v2=val.pop();
                    int v1=val.pop();
                    if(op.peek()=='-') val.push(v1-v2);
                    if(op.peek()=='+') val.push(v1+v2);
                    if(op.peek()=='*') val.push(v1*v2);
                    if(op.peek()=='/') val.push(v1/v2);
                    op.pop();   //v1+v2=A  now i remove +(op.pop())
                }
                op.pop();  //Ata '(' ata k pop   korse kaj shs a
            }
            else{
                if(ch=='+' || ch=='-'){
                    int v2=val.pop();
                    int v1=val.pop();
                    if(op.peek()=='-') val.push(v1-v2);
                    if(op.peek()=='+') val.push(v1+v2);
                    if(op.peek()=='*') val.push(v1*v2);
                    if(op.peek()=='/') val.push(v1/v2);
                    op.pop();
                    op.push(ch);
                }
                if(ch=='/' || ch=='*'){
                    if(op.peek()=='*' || op.peek()=='/'){
                        int v2=val.pop();
                        int v1=val.pop();
                        if(op.peek()=='-') val.push(v1-v2);
                        if(op.peek()=='+') val.push(v1+v2);
                        if(op.peek()=='*') val.push(v1*v2);
                        if(op.peek()=='/') val.push(v1/v2);
                        op.pop();
                        op.push(ch);
                    }
                    else op.push(ch);
                }
            }
        }
        while (val.size()>1) {
            int v2=val.pop();
            int v1=val.pop();
            if(op.peek()=='-') val.push(v1-v2);
            if(op.peek()=='+') val.push(v1+v2);
            if(op.peek()=='*') val.push(v1*v2);
            if(op.peek()=='/') val.push(v1/v2);
            op.pop();
        }
        System.out.println("Result  is: "+val.peek());
    }
}