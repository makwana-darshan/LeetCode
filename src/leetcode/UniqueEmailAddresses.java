package leetcode;

import java.util.HashSet;
import java.util.Set;

public class UniqueEmailAddresses {
    public int numUniqueEmails(String[] emails) {
        Set<String> unique = new HashSet<>();
        for (String email : emails) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            int n = email.length();
            while (i < n) {
                char ch = email.charAt(i);
                if (ch == '@') {
                    break;
                }
                if (ch == '+') {
                    while (i < n && email.charAt(i) != '@') {
                        i++;
                    }
                    break;
                }
                if (ch != '.') {
                    sb.append(ch);
                }
                i++;
            }
            if (i < n) {
                sb.append(email.substring(i));
            }
            unique.add(sb.toString());
        }
        return unique.size();
    }
}
