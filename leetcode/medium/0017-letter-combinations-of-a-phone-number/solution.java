class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        int n = digits.length();
        StringBuilder s = new StringBuilder("");
        recursion(digits, n, s, ans, 0);
        return ans;

    }

    public void recursion(String digits, int n, StringBuilder s, List<String> ans, int idx) {
        HashMap<Character,String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        if(idx == n) {
            ans.add(s.toString());
            return;
        }

        String choice = map.get(digits.charAt(idx));

        for(int i = 0; i < choice.length(); i++) {
            s.append(choice.charAt(i));
            recursion(digits, n, s, ans, idx + 1);
            s.deleteCharAt(s.length() - 1);
        }
    }
}