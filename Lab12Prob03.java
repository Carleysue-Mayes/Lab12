/**
 * File: Lab12.java
 * Class: CSCI 1302
 * @author Carleysue Mayes 
 * Created: MAY 1, 2026
 * Modified: MAY 1, 2026
 * Description: recursion
 */
public class Lab12Prob03 {

    public static String reverseString(String str) {
        return reverseString(str, str.length() - 1);
    }

    private static String reverseString(String str, int index) {
        if (index == 0) {
            return str.charAt(0) + "";
        }

        return str.charAt(index) + reverseString(str, index - 1);
    }

    public static void main(String[] args) {
        System.out.println(reverseString("hello")); 
        System.out.println(reverseString("world")); 
    }
}