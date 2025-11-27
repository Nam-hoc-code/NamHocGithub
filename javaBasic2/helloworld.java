package javaBasic2;
import java.util.HashMap;
import java.util.Scanner;
public class helloworld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "otherwise";
        HashMap<Character,Integer> map = new HashMap<>();
        
        for ( int i = 0; i < s.length() ; i ++) {
            if ( map.containsKey(s.charAt(i)) == false ){
                map.put(s.charAt(i),1);
            }
            else {
                map.put(s.charAt(i),map.get(s.charAt(i)) + 1);
            }
        }

        System.out.println(map);
    }
 

}
