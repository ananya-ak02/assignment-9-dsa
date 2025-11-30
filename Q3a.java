import java.util.*;

// Edge class
class Edge implements Comparable<Edge> {
    int v1;
    int v2;
    int weight;

    Edge(int v1, int v2, int weight) {
        this.v1 = v1;
        this.v2 = v2;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge o) {
        return this.weight - o.weight; 
    }
}

public class Q3a {

    
    private static int findParent(int v, int[] parent) {
        if (parent[v] == v) return v;
        parent[v] = findParent(parent[v], parent);
        return parent[v];
    }

    
    private static Edge[] kruskal(Edge[] edges, int n) {
        Arrays.sort(edges);            

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        Edge[] mst = new Edge[n - 1];
        int count = 0;                 
        int i = 0;                    

        while (count != n - 1 && i < edges.length) {
            Edge curr = edges[i++];
            int v1p = findParent(curr.v1, parent);
            int v2p = findParent(curr.v2, parent);

            if (v1p != v2p) {          
                mst[count++] = curr;
                parent[v1p] = v2p;    
            }
        }

        return mst;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int V = sc.nextInt();
        int E = sc.nextInt();

        Edge[] edges = new Edge[E];

        for (int i = 0; i < E; i++) {
            int v1 = sc.nextInt();
            int v2 = sc.nextInt();
            int weight = sc.nextInt();
            edges[i] = new Edge(v1, v2, weight);
        }

        Edge[] mst = kruskal(edges, V);

       
        for (Edge e : mst) {
            int a = Math.min(e.v1, e.v2);
            int b = Math.max(e.v1, e.v2);
            System.out.println(a + " " + b + " " + e.weight);
        }
        sc.close();
    }
}

