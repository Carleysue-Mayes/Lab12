/**
 * File: Lab12.java
 * Class: CSCI 1302
 * @author Carleysue Mayes 
 * Created: MAY 1, 2026
 * Modified: MAY 1, 2026
 * Description: recursion
 */
public class Lab12Prob01 {

	public static int recursiveAbstract(int num) {
	    if (num == 0) return 1;
	    if (num == 1) return 3;
	    if (num == 2) return 4;

	    return recursiveAbstract(num - 3) * (recursiveAbstract(num - 2) - recursiveAbstract(num - 1));
	}

    public static void main(String[] args) {
       
        for (int i = 0; i < 8; i++) {
            System.out.print(recursiveAbstract(i) + " ");
        }
    }
}