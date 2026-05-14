package index;

import data.VectorPoint;

public class KDNode {


    public VectorPoint point;


    public KDNode left;


    public KDNode right;


    public int axis;

    public KDNode(VectorPoint point, int axis) {
        this.point = point;
        this.axis = axis;
        this.left = null;
        this.right = null;
    }
}