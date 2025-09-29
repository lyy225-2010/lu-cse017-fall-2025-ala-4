import java.util.*;

/**
 * Class with recursive algorithms for counting and permuting characters
 * @author: Lucas Yang
 */
public class Recursion{
    /**
     * Recursively counts the occurrences of a character in a string
     * @param str the string to search
     * @param c the character to count
     * @return the number of times the character appears in the string
     */
    public static int count(String str, char c){
        if(str.length() == 0){
            return 0;
        }
        if(str.charAt(0) == c){
            return 1 + count(str.substring(1), c); 
        }else{
            return 0 + count(str.substring(1), c);
        }
    }

    /**
     * Public wrapper method to generate all permutations of a string
     * @param s the string to permute
     */
    public static void permutations(String s){
        permutations(" ", s);
    }

    /**
     * Recursive helper method to generate all permutations of a string
     * @param s1 the prefix built so far
     * @param s2 the remaining characters to permute
     */
    public static void permutations(String s1, String s2){
        if(s2.length() == 0){
            System.out.println(s1);
            return;
        }

        for(int i = 0; i < s2.length(); i++){
            permutations(s1 + s2.charAt(i), s2.substring(0, i) + s2.substring(i+1));
        }
    }

    /**
     * Main method to test recursive counting and permutation algorithms
     * @param args command line arguments
     */
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a String: ");
        String str = input.nextLine();
        
        System.out.println("Enter a character: ");
        char c = input.nextLine().charAt(0);

        System.out.printf("%s appears %d times in \"%s\"\n\n", c, count(str, c), str);

        System.out.println("Enter a String: ");
        String perm = input.nextLine();

        permutations(perm);
    }
}