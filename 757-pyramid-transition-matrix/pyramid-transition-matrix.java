import java.util.*;

class Solution {
    public boolean pyramidTransition(String bottom, List<String> allowed) {

        HashMap<String, List<Character>> map = new HashMap<>();

        for (String s : allowed) {
            String key = s.substring(0, 2);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s.charAt(2));
        }

        return solve(bottom, map);
    }

    boolean solve(String bottom, HashMap<String, List<Character>> map) {

        if (bottom.length() == 1) {
            return true;
        }

        return build(bottom, 0, new StringBuilder(), map);
    }

    boolean build(String bottom, int index, StringBuilder next,
                  HashMap<String, List<Character>> map) {

        if (index == bottom.length() - 1) {
            return solve(next.toString(), map);
        }

        String key = bottom.substring(index, index + 2);

        if (!map.containsKey(key)) {
            return false;
        }

        for (char c : map.get(key)) {

            next.append(c);

            if (build(bottom, index + 1, next, map)) {
                return true;
            }

            next.deleteCharAt(next.length() - 1);
        }

        return false;
    }
}

        
    
