class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         // Create a HashMap
        Map<String, List<String>> map = new HashMap<>();

        // Traverse every string
        for (String s : strs) {

            // Convert string into character array
            char[] chars = s.toCharArray();

            // Sort the characters
            Arrays.sort(chars);

            // Convert sorted characters back to String
            String key = new String(chars);

            // If key is not present, create a new list
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add original string to its group
            map.get(key).add(s);
        }

        // Return all groups
        return new ArrayList<>(map.values());
    }
}