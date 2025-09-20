public class RemoveDuplicateInString {
    public static void removeDuplicate(String str, int idx, StringBuilder newstr, boolean map[]) {
        if (idx == str.length()) {
            // Base case: we've reached end of string
            System.out.println(newstr);
            return;
        }

        // Recursive case
        char currChar = str.charAt(idx);
        if (map[currChar - 'a']) {
            // duplicate -> skip
            removeDuplicate(str, idx + 1, newstr, map);
        } else {
            // not duplicate -> include it
            map[currChar - 'a'] = true;
            removeDuplicate(str, idx + 1, newstr.append(currChar), map);
        }
    }

    public static void main(String[] args) {
        String str = "appnnacollege";
        removeDuplicate(str, 0, new StringBuilder(""), new boolean[26]);
    }
}
