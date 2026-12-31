package BACKTRACKING;

import java.util.ArrayList;
import java.util.List;

public class LetterComBinationOfPhoneNumber {
      String map[] = {
        "", "", "abc", "def",
        "ghi", "jkl", "mno",
        "pqrs", "tuv", "wxyz"
    };

    void solve(String digits, List<String> ans, StringBuilder output, int index) {
        if(index == digits.length()) {
            ans.add(output.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';
        String letters = map[digit];

        for(int i = 0; i < letters.length(); i++) {
            output.append(letters.charAt(i));

            solve(digits, ans, output, index + 1);

            output.deleteCharAt(output.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();

        if(digits.length() == 0) {
            return ans;
        }

        solve(digits, ans, new StringBuilder(), 0);

        return ans;
    }
    
}
