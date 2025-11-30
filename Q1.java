import java.util.LinkedList;
import java.util.Queue;
import java.io.IOException;
import java.util.Scanner;
public class Q1 {

	public static void bftraversal(int am[][]){
		Queue<Integer> pending=new LinkedList<>();
		boolean visited[]=new boolean[am.length];
		for (int start = 0; start < am.length; start++) {
			if (!visited[start]) {
                // start BFS from this vertex
                pending.add(start);
                visited[start] = true;

		while(!pending.isEmpty()){
			int curr=pending.poll();
			System.out.print(curr+" ");
			for(int i=0;i<am.length;i++){
				if(am[curr][i]==1 && !visited[i]){
					pending.add(i);
					visited[i]=true;
				}
			}
		}
	}
		}
	}

	public static void main(String[] args) throws NumberFormatException, IOException {
        
		 Scanner sc=new Scanner(System.in);
		 int n=sc.nextInt();
		 int e=sc.nextInt();
		 int am[][]= new int[n][n];
		 for(int i=0;i<e;i++){
			 int v1=sc.nextInt();
			 int v2=sc.nextInt();
			 am[v1][v2]=1;
			 am[v2][v1]=1;
		 }
		 bftraversal(am);
		 sc.close();
	}

}