class UnionFind {
    int[] parent;
    int[] size;

    UnionFind(int num) {
        parent=new int[num];
        size=new int[num];
        for (int i = 0; i <num; i++) {
            parent[i]=i;
            size[i]=1;

        }
    }
    public int findParent(int node){
        if(parent[node]==node){
            return node;
    }
       return  parent[node]=findParent(parent[node]);


    }
    public void union(int a,int b){
    int rootA=findParent(a);
    int rootB=findParent(b);

    if(rootA!=rootB){
        if(size[rootA]>=size[rootB]){
            parent[rootB]=rootA;
            size[rootA]+=size[rootB];
        }
        else{
            parent[rootA]=rootB;
            size[rootB]+=size[rootA];
        }
    }

    }

}

public class Main {
    public static void main(String[] args) {
        UnionFind uf = new UnionFind(5);

        uf.union(0, 1);  // Union nodes 0 and 1
        uf.union(1, 2);  // Union nodes 1 and 2
        uf.union(3, 4);  // Union nodes 3 and 4

        System.out.println(uf.findParent(0));  // Output: 0 (root of set containing 0)
        System.out.println(uf.findParent(2));  // Output: 0 (root of set containing 2)
        System.out.println(uf.findParent((3)));  // Output: 3 (root of set containing 3)
        System.out.println(uf.findParent((4)));  // Output: 3 (root of set containing 4)
    }
}