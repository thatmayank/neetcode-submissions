/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {

        List<int[]> events = new ArrayList<>();
        for(int i = 0; i < intervals.size(); i++) {
            events.add(new int[]{intervals.get(i).start, +1});
            events.add(new int[]{intervals.get(i).end,   -1});
        }

        //By sorting this way, events on same time will always have end time (i.e. -1) before start time (i.e. +1)
        events.sort((a, b) -> {
            if(a[0] == b[0]) return Integer.compare(a[1], b[1]);
            else return Integer.compare(a[0], b[0]);
        });

        int count = 0;
        int curr = 0;

        for(int i = 0; i < events.size(); i++) {
            curr += events.get(i)[1];
            count = Math.max(count, curr);
        }

        return count;
    }
}
