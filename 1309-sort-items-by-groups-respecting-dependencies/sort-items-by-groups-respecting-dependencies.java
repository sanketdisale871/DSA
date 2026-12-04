class Solution {

    private static List<Integer> topoSort(List<List<Integer>>graph, int[] inDegree){
        int m = graph.size();

        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>(m);

        // vector<vector<int>>dp;

        for(int i=0;i<m;i++){
            if(inDegree[i]==0){
                queue.offer(i);
            }
        }

        while(!queue.isEmpty()){
            int currNode = queue.poll();
            order.add(currNode);

            for(int neigh:graph.get(currNode)){
                inDegree[neigh]--;

                if(inDegree[neigh]==0){
                    queue.offer(neigh);
                }
            }
        }

        return order.size()==m?order: Collections.emptyList();
    } 

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCnt = m;

        for(int i=0;i<n;i++){
            if(group[i]==-1){
                group[i]= groupCnt++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        List<List<Integer>> groupGraph = new ArrayList<>(groupCnt);

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCnt];

        for(int i=0;i<n;i++){
            itemGraph.add(new ArrayList<>());
        }

        for(int g=0;g<groupCnt;g++){
            groupGraph.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            int toGroup = group[i];

            for(int prev : beforeItems.get(i)){
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                int fromGroup = group[prev];

                if(toGroup != fromGroup){
                    groupGraph.get(fromGroup).add(toGroup);
                    groupIndegree[toGroup]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph,itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph,groupIndegree);


        if(itemOrder.isEmpty() || groupOrder.isEmpty()){
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>(groupCnt);
        
        for(int g=0;g<groupCnt;g++){
            groupedItems.add(new ArrayList<>());
        }

        for(int item:itemOrder){
            groupedItems.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int pos = 0;

        for(int g : groupOrder){
            for(int item: groupedItems.get(g)){
                ans[pos++]=item;
            }
        }
        return ans;
    }
}