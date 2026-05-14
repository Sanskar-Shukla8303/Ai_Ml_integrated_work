package index;

import data.VectorPoint;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KDTree {

    private KDNode root;
    private int k;

    public KDTree(List<VectorPoint> points, int k) {
        this.k = k;

        this.root = buildTree(points, 0);
    }


    private KDNode buildTree(List<VectorPoint> points, int depth) {
        if (points == null || points.isEmpty()) {
            return null;
        }


        int axis = depth % k;


        points.sort(Comparator.comparingDouble(p -> p.get(axis)));


        int medianIndex = points.size() / 2;
        VectorPoint medianPoint = points.get(medianIndex);


        KDNode node = new KDNode(medianPoint, axis);


        List<VectorPoint> leftPoints = new ArrayList<>(points.subList(0, medianIndex));
        List<VectorPoint> rightPoints = new ArrayList<>(points.subList(medianIndex + 1, points.size()));

        node.left = buildTree(leftPoints, depth + 1);
        node.right = buildTree(rightPoints, depth + 1);

        return node;
    }


    public VectorPoint findNearest(VectorPoint target) {
        return nearestNeighbor(root, target, root.point).point;
    }


    private KDNode nearestNeighbor(KDNode node, VectorPoint target, VectorPoint best) {
        if (node == null) return new KDNode(best, 0);


        double dCurrent = node.point.distanceSquared(target);
        double dBest = best.distanceSquared(target);


        if (dCurrent < dBest) {
            best = node.point;
        }


        int axis = node.axis;
        double diff = target.get(axis) - node.point.get(axis);

        KDNode nearSide = (diff < 0) ? node.left : node.right;
        KDNode farSide = (diff < 0) ? node.right : node.left;


        VectorPoint bestCandidate = nearestNeighbor(nearSide, target, best).point;


        if (bestCandidate.distanceSquared(target) < best.distanceSquared(target)) {
            best = bestCandidate;
        }


        if (diff * diff < best.distanceSquared(target)) {
            VectorPoint farCandidate = nearestNeighbor(farSide, target, best).point;
            if (farCandidate.distanceSquared(target) < best.distanceSquared(target)) {
                best = farCandidate;
            }
        }

        return new KDNode(best, 0);
    }
}