import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        isValid("()");
    }
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        char[] f = {'(','[','{'};
        for(char ch : s.toCharArray()){
            if(isLeft(ch,f)){
                stack.push(ch);
            }
            else{
                char target = getLeft(ch);
                boolean flag = true;
                while(!stack.isEmpty()){
                    char top = stack.pop();
                    if(isLeft(top,f)){
                        if(top!=target){
                            return false;
                        }
                        if(top==target){
                            flag = false;
                            break;
                        }
                    }
                }
                if(flag){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
    public static boolean isLeft(char ch,char[] f){
        for(int i = 0;i<3;i++){
            if(ch==f[i]){
                return true;
            }
        }
        return false;
    }
    public static char getLeft(char ch){
        if(ch==')'){
            return '(';
        }
        if(ch==']'){
            return '[';
        }
        return '{';
    }


}
