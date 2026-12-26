class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Boolean> map = new HashMap<>();
        for (int i = 0; i < bulbs.size(); i++) {
            int key = bulbs.get(i);
            map.put(key, !map.getOrDefault(key, false));
        }

        List<Integer> list = new ArrayList<>();
        for (Map.Entry<Integer, Boolean> entry : map.entrySet()) {
            if (entry.getValue()) {
                list.add(entry.getKey());
            }
        }

        Collections.sort(list);
        return list;

    }
}