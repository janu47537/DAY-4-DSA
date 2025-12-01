import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
public class BFS_traversal {
    private Map<Integer,List<Integer>>adjacencyList=new HashMap<>();
    public void addNode(int data){
        adjacencyList.putIfAbsent(data,new ArrayList<>());
    }

    public void Edges(int v,int u){
        addNode(u);
        addNode(v);
        adjacencyList.get(v).add(u);
        adjacencyList.get(u).add(v);
    
    }
    public void Bfs(int data){
        Queue<Integer> queue=new LinkedList<>();
        Set<Integer> visited=new HashSet<>();
        queue.add(data);
        visited.add(data);
        System.out.print("BFS:");
        while(!queue.isEmpty()){

            int current=queue.poll();
            System.out.print(current+" ");
            for(int neighbor:adjacencyList.get(current)){
                if(!visited.contains(neighbor)){
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }

        }
        System.out.println();

    }

    

public static void main(String[]args){
     BFS_traversal graph = new BFS_traversal();
graph.addNode(1);
graph.addNode(2);
graph.addNode(3);
graph.addNode(4);
graph.addNode(5);
graph.addNode(6);
graph.addNode(7);
graph.addNode(4);
graph.addNode(6);
graph.addNode(2);

graph.Edges(1, 2);
graph.Edges(1, 3);
graph.Edges(2, 4);
graph.Edges(2, 5);
graph.Edges(3, 6);
graph.Edges(3, 7);

graph.Bfs(1);

}
}