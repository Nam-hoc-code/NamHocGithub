package GT;

public class leetCode125 {
    public static boolean  isPalindrome(String s) {
    StringBuilder lowerString =  new StringBuilder(); 

    if ( s == "" ){
        return true;
    }

    for (int i = 0; i < s.length(); i ++) {
        char temp = s.charAt(i);
        if ( temp >= 'A' && temp <= 'Z' || temp >= 'a' && temp <= 'z' || temp >= '0' && temp <= '9' ) {
            if (temp >= 'A' && temp <= 'Z') {
                char lowerCaseChar = (char) (temp + 32);
                lowerString.append(lowerCaseChar);
            }
            else {
                lowerString.append(temp);
            }
        }
    }

    // kiểm tra (điều kiện đúng : khi đảo ngược vẫn giống )
    StringBuilder temp = new StringBuilder();

    for (int i = lowerString.length() - 1; i >= 0 ; i--) {
        temp.append(lowerString.charAt(i));
    }
    // System.out.println(lowerString.toString());
    // System.out.println(temp.toString());
        if (lowerString.toString().equals(temp.toString())) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {
        // String s = "mam mam";
        String s = "mam mams";
        System.out.println(isPalindrome(s)); 
    }
}



