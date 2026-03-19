//tc=O(n)
//sc=O(1)
package StringEasy;
public class RemoveOutParanthesis {
    public static String findValidParanthesis(String s) {
        StringBuilder res = new StringBuilder();
        int level = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (level > 0)
                    res.append(c);
                level++;
            } else if (c == ')') {
                level--;
                if (level > 0)
                    res.append(c);
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        String s = "(()())(())";
        String ans = findValidParanthesis(s);
        System.out.println(ans);
    }
}

