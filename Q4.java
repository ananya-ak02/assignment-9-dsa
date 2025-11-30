import java.util.Scanner;

public class Q4 {

	public static int find(boolean visited[],int distance[]){
		int min=-1;
		for(int i=0;i<visited.length;i++){
		if(!visited[i] && (min==-1 || distance[i]<distance[min]))
		min=i;
		}
		return min;
	}


	public static void dijkstra(int am[][]){
		int n=am.length;
		boolean visited[]=new boolean[n];
		int distance[]=new int[n];
		distance[0]=0;

		for(int i=1;i<n;i++)
		distance[i]=Integer.MAX_VALUE;
		for(int i=0;i<n-1;i++){
			int min=find(visited,distance);
			visited[min]=true;
			for(int j=0;j<n;j++){
				if(am[min][j]>0 && !visited[j] && am[min][j]!=Integer.MAX_VALUE){
					int newdist=distance[min]+am[min][j];
					if(newdist<distance[j])
					distance[j]=newdist;
				}
			}
		}
		for(int i=0;i<n;i++)
		System.out.println(i+" "+ distance[i]);
	}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int V = s.nextInt();
		int E = s.nextInt();

		
		 int[][] am = new int[V][V];
		 for (int i = 0; i < E; i++) {
            int v1 = s.nextInt();
            int v2 = s.nextInt();
            int w = s.nextInt();
            am[v1][v2] = w;
            am[v2][v1] = w;  
        }
		dijkstra(am);
		s.close();
	}
}
