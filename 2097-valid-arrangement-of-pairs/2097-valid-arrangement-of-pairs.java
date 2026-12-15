import java.util.*;
class Solution 
{
    public int[][] validArrangement(int[][] pairs) 
    {
        HashMap<Integer, PriorityQueue<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();
        for (int i = 0; i < pairs.length; i++)
        {
            map.putIfAbsent(pairs[i][0], new PriorityQueue<>());
            map.get(pairs[i][0]).add(pairs[i][1]);
            degree.put(pairs[i][0], degree.getOrDefault(pairs[i][0], 0) + 1);
            degree.put(pairs[i][1], degree.getOrDefault(pairs[i][1], 0) - 1);
        }
        int start = pairs[0][0];
        for (int key : degree.keySet())
        {
            if (degree.get(key) == 1)
            {
                start = key;
                break;
            }
        }
        List<Integer> ans = new ArrayList<>();
        dfs(start, map, ans);
        Collections.reverse(ans);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++)
        {
            result[i][0] = ans.get(i);
            result[i][1] = ans.get(i + 1);
        }
        return result;
    }
    public void dfs(int start, HashMap<Integer, PriorityQueue<Integer>> map, List<Integer> ans)
    {
        PriorityQueue<Integer> pq = map.get(start);
        while (pq != null && !pq.isEmpty())
        {
            int next = pq.poll();
            dfs(next, map, ans);
            pq = map.get(start);
        }
        ans.add(start);
    }
}
