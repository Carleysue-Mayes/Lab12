/**
 * File: Lab12.java
 * Class: CSCI 1302
 * @author Carleysue Mayes 
 * Created: MAY 1, 2026
 * Modified: MAY 1, 2026
 * Description: recursion
 */
public class Lab12Prob02 {

    public static String reverseString(String str) {
      
        if (str.length() == 1) {
            return str;
        }

    
        return str.charAt(str.length() - 1) + reverseString(str.substring(0, str.length() - 1));
    }

    public static void main(String[] args) {
        System.out.println(reverseString("hello")); 
        System.out.println(reverseString("java"));
    }
}