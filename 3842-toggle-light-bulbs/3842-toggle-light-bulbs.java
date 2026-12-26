class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int cnt = 1;
        int n = bulbs.size();
        List<Integer> ans = new ArrayList<>();
        Collections.sort(bulbs);
        for (int i = 0; i < n - 1; ++i) {
            if (bulbs.get(i + 1).equals(bulbs.get(i))) {
                ++cnt;
            } else {
                if ((cnt & 1) != 0) {
                    ans.add(bulbs.get(i));
                }
                cnt = 1;
            }
        }
        if ((cnt & 1) != 0) {
            ans.add(bulbs.get(n - 1));
        }
        return ans;
    }
}