package functions;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedListTabulatedFunction  implements TabulatedFunction,Externalizable{

    private static class FunctionNode {
        FunctionPoint point;
        FunctionNode prev;
        FunctionNode next;
        
        FunctionNode(FunctionPoint point) {
            this.point = point;
        }
    }

    private FunctionNode head;
    private int pointsCount;
    private FunctionNode lastacces;
    private int lastaccesindex;



    public Iterator<FunctionPoint> iterator() {
        return new Iterator<FunctionPoint>() {
            private FunctionNode currentNode = head.next;

            public boolean hasNext() {
                return currentNode != head;
            }

            public FunctionPoint next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No more points");
                }
                FunctionPoint point = new FunctionPoint(currentNode.point);
                currentNode = currentNode.next;
                return point;
            }

            public void remove() {
                throw new UnsupportedOperationException("Remove operation is not supported");
            }
        };
    }

    public static class LinkedListTabulatedFunctionFactory implements TabulatedFunctionFactory {

        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, int pointsCount) {
            return new LinkedListTabulatedFunction(leftX, rightX, pointsCount);
        }

        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, double[] values) {
            return new LinkedListTabulatedFunction(leftX, rightX, values);
        }

        public TabulatedFunction createTabulatedFunction(FunctionPoint[] points) {
            return new LinkedListTabulatedFunction(points);
        }
    }

    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(pointsCount);
        FunctionNode curr = head.next;
        while (curr != head) {
            out.writeDouble(curr.point.getX());
            out.writeDouble(curr.point.getY());
            curr = curr.next;
        }
    }
    

    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        head = null;
        pointsCount = in.readInt();
        for (int i = 0; i < pointsCount; i++) {
            double x = in.readDouble();
            double y = in.readDouble();
            addNodeToTail().point = new FunctionPoint(x,y);
        }
    }

    public String toString(){
        String s = "{";
        FunctionNode curr = head.next;
        while(curr != head){
            s+= curr.point.toString();
            if (curr.next != head){
                s+= ", ";
            }
            curr = curr.next;
        }
        s+="}";
        return s;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TabulatedFunction)) return false;
        
        TabulatedFunction oth = (TabulatedFunction) o;
        
        if (this.getPointsCount() != oth.getPointsCount()) return false;

        if(o instanceof LinkedListTabulatedFunction){
            LinkedListTabulatedFunction next = (LinkedListTabulatedFunction) o;
            FunctionNode thiscurr = head.next;
            FunctionNode nextcurr = next.head.next;
            while(thiscurr != head){
                if(!(thiscurr.point.equals(nextcurr.point))){
                    return false;
                }
                thiscurr = thiscurr.next;
                nextcurr = nextcurr.next;
            }

        }
        else{
            for (int i = 0; i < pointsCount; i++) {
                FunctionPoint pp = this.getPoint(i);
                FunctionPoint othpp = oth.getPoint(i);
                if (!pp.equals(othpp)) {
                    return false;
                }
            } 
        }  
        return true;
    }

    public int hashCode(){
        int hash = pointsCount;
        FunctionNode curr = head.next;
        while(curr != head){
            hash = 17 * hash + curr.point.hashCode();
            curr = curr.next;
        }
        return hash;
    }

    public Object clone(){
        LinkedListTabulatedFunction newlist = new LinkedListTabulatedFunction();
        FunctionNode nextcurr = new FunctionNode(null);
        newlist.head = nextcurr;
        FunctionNode thiscurr = head.next;
        newlist.pointsCount = 1;
        FunctionNode nextprev = nextcurr;

        while(thiscurr != head){
            FunctionNode newnode = new FunctionNode((FunctionPoint) thiscurr.point.clone());
            newnode.prev = nextprev;
            nextprev.next = newnode;
            nextprev = newnode;
            thiscurr = thiscurr.next;
            newlist.pointsCount++;
        }

        nextprev.next = newlist.head;
        newlist.head.prev = nextprev;
        return newlist;
    }

    private FunctionNode getNodeByIndex(int index)throws IndexOutOfBoundsException{
        if(index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:index inccorect");}
        
        FunctionNode curr;
        int currindex;
        if (Math.abs(index - lastaccesindex) < Math.abs(index)) {
            curr = lastacces;
            currindex = lastaccesindex;
        } else {
            curr = head.next;
            currindex = 0;
        }
        while (currindex != index) {
            if (currindex < index) {
                curr = curr.next;
                currindex++;
            } else {
                curr = curr.prev;
                currindex--;
            }
        }
        
        lastacces = curr;
        lastaccesindex = index;
        return curr;
    }

    private FunctionNode addNodeToTail(){
        FunctionNode newnode = new FunctionNode(null);
        newnode.prev = head.prev;
        newnode.next = head;
        head.prev.next = newnode;
        head.prev = newnode;
        return newnode;
    }

    private FunctionNode addNodeByIndex(int index)throws IndexOutOfBoundsException{
        if (index < 0 || index > pointsCount){throw new FunctionPointIndexOutOBoundsException ("Error:index inccorect");}
        FunctionNode newnode = new FunctionNode(null);
        FunctionNode insnode = getNodeByIndex(index);
        newnode.prev = insnode.prev;
        newnode.next = insnode;
        insnode.prev.next = newnode;
        insnode.prev = newnode;
        pointsCount++;

        if (index <= lastaccesindex) {
            lastaccesindex++;
        }
        
        return newnode;
    }

    private FunctionNode deleteNodeByIndex(int index)throws Exception{
        if(index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:index inccorect");}
        if (index < 3){throw new IllegalStateException("Error:false point counter");}
        FunctionNode delnode = getNodeByIndex(index);
        
        delnode.prev.next = delnode.next;
        delnode.next.prev = delnode.prev;
        
        pointsCount--;
        
        if (index == lastaccesindex) {
            lastacces = (lastaccesindex == pointsCount) ? head.next : lastacces.next;
        } else if (index < lastaccesindex) {
            lastaccesindex--;
        }
        
        return delnode;
    }

    public LinkedListTabulatedFunction(){
        this.pointsCount = 0;
        this.lastaccesindex = 0;
        head = new FunctionNode(null);
        head.prev = head.next = head = lastacces;
    }

    public LinkedListTabulatedFunction(FunctionPoint[] ppoints) {
        if (ppoints.length < 2) {
            throw new IllegalArgumentException("more than two");
        }
        
        for (int i = 1; i < ppoints.length; i++) {
            if (ppoints[i].getX() <= ppoints[i-1].getX()) {
                throw new IllegalArgumentException("points must be sorted by level");
            }
        }

        //this.points = Arrays.copyOf(ppoints, ppoints.length);
        this.pointsCount = ppoints.length;
        head = new FunctionNode(null);
        lastacces = head.prev = head.next = head;

        for(int i = 0; i < pointsCount; i++){
            addNodeToTail().point = ppoints[i];
        }
    }

    public  LinkedListTabulatedFunction(double leftX, double rightX, int pointsCount){
        if (leftX >= rightX) {throw new IllegalArgumentException("Error:left border must be small then right");}
        if (pointsCount < 2) {throw new IllegalArgumentException("Error:points count must be small then 2");}
        this.pointsCount = pointsCount;
        head = new FunctionNode(null);
        head.prev = head.next = head;
        double step = (rightX - leftX)/(pointsCount  - 1);
        for(int i = 0; i < pointsCount; i++){
            double p = leftX + step*i;
            addNodeToTail().point = new FunctionPoint(p, 0.0);
        }
        lastacces = head.prev;
        lastaccesindex = pointsCount-1;
    }

    public LinkedListTabulatedFunction(double leftX, double rightX, double[] values){
        if (leftX >= rightX) {throw new IllegalArgumentException("Error:left border must be small then right");}
        this.pointsCount = values.length;
        if (pointsCount < 2) {throw new IllegalArgumentException("Error:points count must be small then 2");}
        head = new FunctionNode(null);
        head.prev = head.next = head;
        double step = (rightX - leftX)/ (pointsCount - 1);
        for(int i = 0; i < pointsCount; i++){
            double p = leftX + step*i;
            addNodeToTail().point = new FunctionPoint(p, values[i]);
        }
        lastacces = head.prev;
        lastaccesindex = pointsCount-1;
    }

    public double getLeftDomainBorder(){
        return head.next.point.getX();
    }

    public double getRightDomainBorder(){
        return head.prev.point.getX();
    }

    public double getFunctionValue(double x){
        if(x < getLeftDomainBorder() || x > getRightDomainBorder()){
            return Double.NaN;
        }
        else{
            FunctionNode curr = head.next;
            while (curr.next != head) {
                double x1 = curr.point.getX();
                double x2 = curr.next.point.getX();
                if (x >= x1 && x <= x2){
                    double y1 = curr.point.getY();
                    double y2 = curr.next.point.getY();
                    
                    return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
                }
                curr = curr.next;
            }    
            return Double.NaN;
        }
    }

    public int getPointsCount(){
        return pointsCount;
    }

    public FunctionPoint getPoint(int index)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        FunctionNode node = getNodeByIndex(index);
        return new FunctionPoint(node.point);
    }

    public void setPoint(int index, FunctionPoint point)throws Exception{
        /*if(point.getX() < getLeftDomainBorder() || point.getX() > getRightDomainBorder()){
            System.out.println("out of range");
        }*/
        if (index < 1 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        FunctionNode node = getNodeByIndex(index);
        FunctionNode xleft = node.prev;
        FunctionNode xright = node.next;
        if(point.getX() >  xleft.point.getX() && point.getX() < xright.point.getX())
        {
            node.point.setX(point.getX());
            node.point.setY(point.getY());
        }
        else{
            throw new InappropriateFunctionpointExcetion("Error:point does not lie of the domain");
        }
    }

    public double getPointX(int index)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        return getNodeByIndex(index).point.getX();
    }

    public void setPointX(int index, double x)throws Exception {
        /*if(x < getLeftDomainBorder() || x > getRightDomainBorder()){
            System.out.println("out of range");
        }*/
        if (index < 1 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        FunctionNode node = getNodeByIndex(index);
        FunctionNode xleft = node.prev;
        FunctionNode xright = node.next;
        if(x >  xleft.point.getX() && x < xright.point.getX())
        {
            node.point.setX(x);
        }
        else{
            throw new InappropriateFunctionpointExcetion("Error:point does not lie of the domain");
        }
    }

    public double getPointY(int index)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        return getNodeByIndex(index).point.getY();
    }

    public void setPointY(int index, double y)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        getNodeByIndex(index).point.setY(y);
    }

    public void deletePoint(int index)throws Exception{
        deleteNodeByIndex(index);
    }

    public void addPoint(FunctionPoint point)throws Exception{

        int ind = 0;
        FunctionNode curr = head.next;
        while (curr!= head && curr.point.getX() < point.getX()) {
            curr = curr.next;
            ind++;
        }
        

        if (Math.abs(curr.point.getX() - point.getX()) < 1e-10) {
            throw new InappropriateFunctionpointExcetion("Error:point does twice");
        }
        FunctionNode node = addNodeByIndex(ind);
        node.point = new FunctionPoint(point);
        pointsCount++;
    }

    public void print() {
        System.out.println("Lfunc:");
        FunctionNode p = head.next;
        int i = 0;
        while(p != head){
            System.out.println(i + ": x:" + p.point.getX() + " y:" + p.point.getY()); 
            i++;
            p = p.next;
        }
    }
}