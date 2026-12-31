
import java.util.*;

class Solution {
    public String[] findWords(String[] words) {

        String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        ArrayList<String> result = new ArrayList<>();

        for (String word : words) {

            String lower = word.toLowerCase();

            String row = "";

            if (row1.contains(String.valueOf(lower.charAt(0)))) {
                row = row1;
            }
            else if (row2.contains(String.valueOf(lower.charAt(0)))) {
                row = row2;
            }
            else {
                row = row3;
            }

            boolean valid = true;

            for (int i = 0; i < lower.length(); i++) {

                if (!row.contains(String.valueOf(lower.charAt(i)))) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                result.add(word);
            }
        }

        return result.toArray(new String[0]);
    }
}


        
    
