package com.snpsu.graphs.Traversal.DFS;

import com.snpsu.graphs.Traversal.BFS.GraphBFS;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GraphDFS {
    int v;
    GraphDFS(int v){
        this.v = v;
    }
    private void dfsRec(int srcNode ,HashMap<Integer , ArrayList<Integer>> adjList,
                        boolean[] visited , ArrayList<Integer> ans){
        visited[srcNode] = true;
        ans.add(srcNode);

        for(int neighbour : adjList.get(srcNode)){
            if(!visited[neighbour]){
                dfsRec(neighbour , adjList, visited , ans);
            }
        }

    }
    ArrayList<Integer>dfsTraversal(HashMap<Integer , ArrayList<Integer>> adjList){
        boolean[] visited = new boolean[v];
        ArrayList<Integer> ans = new ArrayList<>();
        dfsRec(0,adjList, visited, ans);


        return ans;

    }

}
class DriverCode{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of node and edges: ");
        int n = sc.nextInt(); // no of nodes
        int e = sc.nextInt(); // no of edges

        // adjacency List
        HashMap<Integer , ArrayList<Integer>> adjList = new HashMap<>();

        //  creating an empty arrayList for every node
        for(int i= 0; i< n ; i++){
            adjList.put(i, new ArrayList<>());

        }

        //add edges
        for(int i =1; i<=e ; i++){
            System.out.println("Enter Edge " + i + " :" );
            int u = sc.nextInt();
            int v = sc.nextInt();

            adjList.get(u).add(v);
            adjList.get(v).add(u);

        }
        // print Adjlist (optional)
        System.out.println("adjList:");
        for(int i: adjList.keySet()){
            System.out.println(i + " -> " + adjList.get(i));

        }
//        GraphBFS bfs = new GraphBFS(n);;
//
//        ArrayList<Integer> ans = bfs.bfsTraversal(adjList);
//        System.out.println("BFS Traversal: ");
//        for(int i : ans){
//            System.out.println(i + " ");
//        }
//
        // call dfsTraversal call()
        GraphDFS dfs = new GraphDFS(n);
        ArrayList<Integer> ans = dfs.dfsTraversal(adjList);
        System.out.println("DFS Traversal: ");
        for(int i : ans){
            System.out.println(i + " ");
        }

    }
}


