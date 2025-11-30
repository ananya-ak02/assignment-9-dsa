import java.util.Scanner;

public class Q3b {
	public static int find(boolean visited[],int weight[]){
		int min=-1;
		for(int i=0;i<visited.length;i++){
			if(!visited[i] && (min==-1 || weight[i]<weight[min]))
			min=i;
		}
		return min;
	}
	public static void prims(int am[][]){
		int n=am.length;
		boolean visited[]=new boolean[n];
		int parent[]=new int[n];
		int weight[]=new int[n];
		parent[0]=-1;
		weight[0]=0;
		for(int i=1;i<n;i++){
			weight[i]=Integer.MAX_VALUE;
		}
		for(int i=0;i<n-1;i++){
			int min=find(visited,weight);
			visited[min] = true;
			//explore neighbours
			for(int j=0;j<n;j++){
				if(am[min][j]!=0 && !visited[j]){
					if(weight[j]>am[min][j]){
						weight[j]=am[min][j];
						parent[j]=min;
					}
				}
			}
		}
		 for(int i=1;i<n;i++){
int v1 = Math.min(i, parent[i]);
int v2 = Math.max(i, parent[i]);
System.out.println(v1 + " " + v2 + " " + weight[i]);

		 }
	}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int V = s.nextInt();
		int E = s.nextInt();

		
		 int am[][]=new int[V][V];
		 for(int i=0;i<E;i++){
			 int v1=s.nextInt();
			 int v2=s.nextInt();
			 int weight=s.nextInt();
			 am[v1][v2]=weight;
			 am[v2][v1]=weight;
		 }
		prims(am);
		s.close();
	}
}
