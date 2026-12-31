class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append("#").append(str);
        }
        return sb.toString();
    }

    //decode의
    //시간복잡도: O(N)
    //공간복잡도: O(N)

    public List<String> decode(String str) {
        List<String> answer = new ArrayList<>();
        int start = 0;

        while (start < str.length()) {
            int hashIdx = start;
            while (str.charAt(hashIdx) != '#') {
                hashIdx++;
            }

            int len = Integer.parseInt(str.substring(start, hashIdx));
            int wordStart = hashIdx + 1;
            int wordEnd = wordStart + len;

            answer.add(str.substring(wordStart, wordEnd));
            start = wordEnd;
        }

        return answer;
    }
}
