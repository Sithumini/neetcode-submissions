class Solution {
    public int compress(char[] chars) {
        int len = chars.length;
        int idx = 0;

        for (int i = 0; i < len;) {
            char ch = chars[i];
            int count = 0;
            while (i < len && ch == chars[i]) {
                count++;
                i++;
            }
            chars[idx++] = ch;
            if (count > 1) {
                for (char dig : Integer.toString(count).toCharArray()) {
                    chars[idx++] = dig;
                }
            }
        }
        return idx;
    }
}