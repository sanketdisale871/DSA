class DisjointSet{
    public List<Integer>parent = new ArrayList<>();
    public List<Integer>size = new ArrayList<>();

    DisjointSet(int siz){
        for(int i=0;i<=siz;i++){
            parent.add(i);
            size.add(1);
        }
    }

    public int findUltPar(int node){
        if(parent.get(node)==node){
            return node;
        }

        int ultParent = findUltPar(parent.get(node));
        parent.set(node,ultParent);

        // return parent.get(node)=findUltPar(parent.get(node));
        return ultParent;
    }

    public void unionBySize(int u,int v){
        int ultU = findUltPar(u);
        int ultV = findUltPar(v);

        if(ultU==ultV){
            return; 
        }

        if(size.get(ultU)<size.get(ultV)){
            size.set(ultV,size.get(ultV)+size.get(ultU));
            parent.set(ultU,ultV);
        }
        else{
            size.set(ultU,size.get(ultU)+size.get(ultV));
            parent.set(ultV,ultU);
        }
    }
}

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        DisjointSet ds = new DisjointSet(n);

        Map<Integer,List<Character>>chars = new HashMap<>();
        Map<Integer,List<Integer>>indices = new HashMap<>();


        for(List<Integer> p:pairs){
            ds.unionBySize(p.get(0),p.get(1));
        }

        for(int i=0;i<n;i++){
            int ultPar = ds.findUltPar(i);

            chars.computeIfAbsent(ultPar,k->new ArrayList<>()).add(s.charAt(i));
            indices.computeIfAbsent(ultPar,k->new ArrayList<>()).add(i);
        }

        // char[] arr = s.toCharArray();
        StringBuilder res = new StringBuilder(s);

        for(int root:chars.keySet()){
            List<Character>ch = chars.get(root);
            List<Integer> idx = indices.get(root);

            Collections.sort(ch);
            Collections.sort(idx);

            for(int i=0;i<ch.size();i++){
                // arr[idx.get(i)]=ch.get(i);
                // arr.set(idx.get(i),ch.get(i));
                res.setCharAt(idx.get(i),ch.get(i));
            }
        }

        return res.toString();
    }
}