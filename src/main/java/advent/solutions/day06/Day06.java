package advent.solutions.day06;

import advent.solutions.Solution;
import advent.utils.Parsing;
import org.jgrapht.GraphPath;
import org.jgrapht.Graphs;
import org.jgrapht.alg.shortestpath.BFSShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.springframework.stereotype.Service;

@Service
public class Day06 implements Solution {
    @Override
    public int day() {
        return 6;
    }

    @Override
    public Object part1(String input) {
        var connections = Parsing.lines(input);

        var graph = new SimpleGraph<>(DefaultEdge.class);
        for (var conn : connections) {
            var nodeStr = conn.split("-");
            var node = Integer.parseInt(nodeStr[0]);
            graph.addVertex(node);

            var connNodesStr = nodeStr[1].split(",");
            for (var connNode : connNodesStr) {
                var connNodeInt = Integer.parseInt(connNode);
                Graphs.addEdgeWithVertices(graph, node, connNodeInt);
            }
        }

        var corners = graph.vertexSet().stream().filter(v -> graph.degreeOf(v) == 2).toList();
        var side = (int) Math.sqrt(graph.vertexSet().size());
        var path1 = BFSShortestPath.findPathBetween(graph, corners.get(0), corners.get(1));
        GraphPath<Object, DefaultEdge> path2;

        if (path1.getVertexList().size() == side) {
            path2 = BFSShortestPath.findPathBetween(graph, corners.get(2), corners.get(3));
        } else {
            path1 = BFSShortestPath.findPathBetween(graph, corners.get(0), corners.get(2));
            path2 = BFSShortestPath.findPathBetween(graph, corners.get(1), corners.get(3));
        }

        var m1 = path1.getVertexList().get(side / 2);
        var m2 = path2.getVertexList().get(side / 2);

        var path = BFSShortestPath.findPathBetween(graph, m1, m2);
        return path.getVertexList().get(side / 2);
    }

    @Override
    public Object part2(String input) {
        return null;
    }
}
