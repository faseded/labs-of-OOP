package functions;
import java.util.Arrays;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayTabulatedFunction implements TabulatedFunction, Externalizable {
    private FunctionPoint[] points;
    private int pointsCount;



    public Iterator<FunctionPoint> iterator() {
        return new Iterator<FunctionPoint>() {
            private int index = 0;

            public boolean hasNext() {
                return index < pointsCount;
            }

            public FunctionPoint next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No more points");
                }
                return new FunctionPoint(points[index++]);
            }

            public void remove() {
                throw new UnsupportedOperationException("Remove operation is not supported");
            }
        };
    }

    public static class ArrayTabulatedFunctionFactory implements TabulatedFunctionFactory {
        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, int pointsCount) {
            return new ArrayTabulatedFunction(leftX, rightX, pointsCount);
        }

        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, double[] values) {
            return new ArrayTabulatedFunction(leftX, rightX, values);
        }

        public TabulatedFunction createTabulatedFunction(FunctionPoint[] points) {
            return new ArrayTabulatedFunction(points);
        }
    }


    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(pointsCount);
        for (int i = 0; i < pointsCount; i++) {
            out.writeDouble(points[i].getX());
            out.writeDouble(points[i].getY());
        }
    }

    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        pointsCount = in.readInt();
        points = new FunctionPoint[pointsCount];
        for (int i = 0; i < pointsCount; i++) {
            double x = in.readDouble();
            double y = in.readDouble();
            points[i] = new FunctionPoint(x, y);
        }
    }



    public String toString(){
        String s = "{";
        for(int i = 0; i < pointsCount; i++){
            s += points[i].toString();
            if(i != pointsCount - 1){
                s+= ", ";
            }
        }
        s+="}";
        return s;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TabulatedFunction)) return false;
        
        TabulatedFunction oth = (TabulatedFunction) o;
        
        if (this.getPointsCount() != oth.getPointsCount()) return false;

        if(o instanceof ArrayTabulatedFunction){
            ArrayTabulatedFunction next = (ArrayTabulatedFunction) o;
            for(int i = 0; i < pointsCount; i++){
                if(!(this.points[i].equals(next.points[i]))){
                    return false;
                }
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

    public int hashCode() {
        int hash = pointsCount;
        for (int i = 0; i < pointsCount; i++) {
            hash = 17 * hash + points[i].hashCode();
        }
        return hash;
    }

    public Object clone() {
        ArrayTabulatedFunction cl = new ArrayTabulatedFunction(pointsCount);
        for (int i = 0; i < pointsCount; i++) {
            cl.points[i] = (FunctionPoint) points[i].clone();
        }
        cl.pointsCount = pointsCount;
        return cl;
    }

    public ArrayTabulatedFunction(int i){
        this.pointsCount = i;
        this.points = new FunctionPoint[pointsCount *2];
    }

    public ArrayTabulatedFunction(){
        this.pointsCount = 0;
        this.points = new FunctionPoint[pointsCount *2];
    }

    public ArrayTabulatedFunction(FunctionPoint[] ppoints) {
        if (ppoints.length < 2) {
            throw new IllegalArgumentException("more than two");
        }
        
        for (int i = 1; i < ppoints.length; i++) {
            if (ppoints[i].getX() <= ppoints[i-1].getX()) {
                throw new IllegalArgumentException("points must be sorted by level");
            }
        }
        this.points = Arrays.copyOf(ppoints, ppoints.length);
        this.pointsCount = ppoints.length;
    }

    public ArrayTabulatedFunction(double leftX, double rightX, int pointsCount){
        if (leftX >= rightX) {throw new IllegalArgumentException("Error:left border must be small then right");}
        if (pointsCount < 2) {throw new IllegalArgumentException("Error:points count must be small then 2");}
        this.pointsCount = pointsCount;
        this.points = new FunctionPoint[pointsCount *2];
        double step = (rightX - leftX)/(pointsCount  - 1);
        for(int i = 0; i < pointsCount; i++){
            double p = leftX + step*i;
            points[i] = new FunctionPoint(p, 0.0);
        }
    }

    public ArrayTabulatedFunction(double leftX, double rightX, double[] values){
        if (leftX >= rightX) {throw new IllegalArgumentException("Error:left border must be small then right");}
        this.pointsCount = values.length;
        if (pointsCount < 2) {throw new IllegalArgumentException("Error:points count must be small then 2");}
        this.points = new FunctionPoint[pointsCount*2];
        double step = (rightX - leftX)/ (pointsCount - 1);
        for(int i = 0; i < pointsCount; i++){
            double p = leftX + step*i;
            points[i] = new FunctionPoint(p, values[i]);
        }
    }

    public double getLeftDomainBorder(){
        return points[0].getX();
    }

    public double getRightDomainBorder(){
        for (int i = pointsCount - 1; i >= 0; i--) {
            if (points[i] != null) {
                return points[i].getX();
            }
        }
        return Double.NaN;
    }

    public double getFunctionValue(double x){
        if(x < getLeftDomainBorder() || x > getRightDomainBorder()){
            return Double.NaN;
        }
        else{
            for (int i = 0; i < pointsCount- 1; i++) {
                double x1 = points[i].getX();
                double x2 = points[i + 1].getX();
                
                if (x >= x1 && x <= x2) {
                    double y1 = points[i].getY();
                    double y2 = points[i + 1].getY();
                    
                    return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
                }
            }
            
            return Double.NaN;
        }
    }

    public int getPointsCount(){
        return pointsCount;
    }

    public FunctionPoint getPoint(int index)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        return new FunctionPoint(points[index]);
    }
    
    public void setPoint(int index, FunctionPoint point)throws Exception{
        /*if(point.getX() < getLeftDomainBorder() || point.getX() > getRightDomainBorder()){
            System.out.println("out of range");
        }*/
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        int xleft = index - 1 == -1 ? index : index-1;
        int xright = index + 1 == pointsCount ? index : index+1;
        if(point.getX() >  points[xleft].getX() && point.getX() < points[xright].getX())
        {
            points[index].setX(point.getX());
            points[index].setY(point.getY());
        }
        else{
            throw new InappropriateFunctionpointExcetion("Error:point does not lie of the domain");
        }
    }

    public double getPointX(int index)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        return points[index].getX();
    }

    public void setPointX(int index, double x)throws Exception {
        /*if(x < getLeftDomainBorder() || x > getRightDomainBorder()){
            System.out.println("out of range");
        }*/
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        int xleft = index - 1 == -1 ? index : index-1;
        int xright = index + 1 == pointsCount ? index : index+1;
        if(x >  points[xleft].getX() && x < points[xright].getX()){
            points[index].setX(x);
        }
        else{
            throw new InappropriateFunctionpointExcetion("Error:point does not lie of the domain");
        }
    }
    
    public double getPointY(int index)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        return points[index].getY();
    }

    public void setPointY(int index, double y)throws IndexOutOfBoundsException{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        points[index].setY(y);
    }

    public void deletePoint(int index)throws Exception{
        if (index < 0 || index >= pointsCount) {throw new FunctionPointIndexOutOBoundsException ("Error:point out of bounds");}
        if (index < 3){throw new IllegalStateException("Error:false point counter");}
        for (int i = index; i < pointsCount - 1; i++) {
            points[i] = points[i + 1];
        }
        
        pointsCount--;
        points[pointsCount] = null;
    }

    public void addPoint(FunctionPoint point)throws Exception{
        if (pointsCount >= points.length) {
            FunctionPoint[] newp = new FunctionPoint[points.length *2];
            System.arraycopy(points, 0, newp, 0, pointsCount);
            points = newp;
        }

        int index = 0;
        while (index < pointsCount && points[index].getX() < point.getX()) {
            index++;
        }

        if (index < pointsCount && Math.abs(points[index].getX() - point.getX()) < 1e-10) {
            throw new InappropriateFunctionpointExcetion("Error:point does twice");
        }
        System.arraycopy(points, index, points, index + 1, pointsCount - index);
        points[index] = new FunctionPoint(point);
        pointsCount++;
    }

    public void print() {
        System.out.println("Afunc:");
        for (int i = 0; i < pointsCount; i++) {
            System.out.println(i + ": x:" + points[i].getX() + " y:" + points[i].getY());
        }
    }
}