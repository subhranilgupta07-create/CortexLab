import java.util.*;
class Solution
{
    public List<String> findItinerary(List<List<String>> tickets)
    {
        HashMap<String, PriorityQueue<String>> map = new HashMap<>();
        for (List<String> ticket : tickets)
        {
            map.putIfAbsent(ticket.get(0), new PriorityQueue<>());
            map.get(ticket.get(0)).add(ticket.get(1));
        }
        List<String> ans = new ArrayList<>();
        dfs("JFK", map, ans);
        Collections.reverse(ans);
        return ans;
    }
    public void dfs(String start, HashMap<String, PriorityQueue<String>> map, List<String> ans)
    {
        PriorityQueue<String> pq = map.get(start);
        while (pq != null && !pq.isEmpty())
        {
            String next = pq.poll();
            dfs(next, map, ans);
            pq = map.get(start);
        }
        ans.add(start);
    }
}