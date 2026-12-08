import java.util.*;

class Solution {
    int[] leds = {8, 4, 2, 1, 32, 16, 8, 4, 2, 1};

    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<>();
        dfs(turnedOn, 0, 0, 0, ans);
        return ans;
    }

    void dfs(int leftToTurnOn, int idx, int hour, int minute, List<String> ans) {
        if (hour > 11 || minute > 59) return; // invalid clock time
        if (leftToTurnOn == 0) {              // picked enough LEDs
            ans.add(hour + ":" + (minute < 10 ? "0" + minute : minute));
            return;
        }
        for (int i = idx; i < leds.length; i++) {
            if (i < 4) {
                dfs(leftToTurnOn - 1, i + 1, hour + leds[i], minute, ans);
            } else {
                dfs(leftToTurnOn - 1, i + 1, hour, minute + leds[i], ans);
            }
        }
    }
}