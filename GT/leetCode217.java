package GT;

import  java.util.*;
public class leetCode217 {
    public static void main(String[] args) {
        int[] sn = {1,2,3,1};
        boolean test = false;
        Set<Integer> hashset = new HashSet<>();
        for (int i = 0; i < sn.length ; i ++) {
            if (hashset.contains(sn[i])) {
                test = true;
                break;
            }
            else {
                hashset.add(sn[i]);
            }

        }
        System.out.println(test);
    }
}
