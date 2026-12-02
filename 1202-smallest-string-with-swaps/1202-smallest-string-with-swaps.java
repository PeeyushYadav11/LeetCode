class Solution {
    int[] parent;
    int find(int x){
        if(parent[x]!=x) parent[x]=find(parent[x]);
        return parent[x];
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        parent =new int[n];
        for(int i=0; i<n; i++){
            parent[i]=i;
        }
        for(List<Integer> p:pairs){
            int a = find(p.get(0));
            int b= find(p.get(1));
            if(a!=b) parent[a]=b;
        }

        Map<Integer , PriorityQueue<Character>> map =new HashMap<>();
        for(int i=0;i<n;i++){
            int root =find(i);
            map.putIfAbsent(root,new PriorityQueue<>());
            map.get(root).add(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++){
            sb.append(map.get(find(i)).poll());
        }
        return sb.toString();
    }
}