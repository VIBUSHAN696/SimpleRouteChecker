/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simplecityrouteechecker;

/**
 *
 * @author sival
 */



public class BFS {

    public static String findPath(
            Graph graph, String start, String destination) {

        int startIndex = graph.getCityIndex(start);
        int endIndex = graph.getCityIndex(destination);

        if (startIndex == -1 || endIndex == -1) {
            return "City not found!";
        }

        int n = graph.getCityCount();

        boolean[] visited = new boolean[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = -1;
        }

        CustomQueue queue = new CustomQueue(n);

        visited[startIndex] = true;
        queue.enqueue(startIndex);

        while (!queue.isEmpty()) {

            int current = queue.dequeue();

            if (current == endIndex) {
                break;
            }

            for (int i = 0; i < n; i++) {

                if (graph.hasRoad(current, i)
                        && !visited[i]) {

                    visited[i] = true;
                    parent[i] = current;

                    queue.enqueue(i);
                }
            }
        }

        if (!visited[endIndex]) {
            return "No route found between these cities!";
        }

        CustomStack path = new CustomStack(n);

        int current = endIndex;

        while (current != -1) {
            path.push(current);
            current = parent[current];
        }

        StringBuilder result = new StringBuilder();

        while (!path.isEmpty()) {

            int city = path.pop();

            result.append(graph.getCityName(city));

            if (!path.isEmpty()) {
                result.append(" -> ");
            }
        }

        return "BFS Route:\n" + result;
    }
}
