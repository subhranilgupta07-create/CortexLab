import java.util.*;
class Solution
{
    public String destCity(List<List<String>> paths)
    {
        HashMap<String, String> map = new HashMap<>();
        for (List<String> path : paths)
        {
            map.put(path.get(0), path.get(1));
        }
        HashMap<String, String> revMap = new HashMap<>();
        for (String key : map.keySet())
        {
            revMap.put(map.get(key), key);
        }
        for (String key : map.values())
        {
            if (!map.containsKey(key))
            {
                return key;
            }
        }
        return null;
    }
}