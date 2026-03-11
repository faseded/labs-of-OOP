package functions;
//import java.util.Iterator;

public interface TabulatedFunction extends Function, Cloneable, Iterable<FunctionPoint> {

    int getPointsCount();
    
    FunctionPoint getPoint(int index)throws IndexOutOfBoundsException;
    
    void setPoint(int index, FunctionPoint point)throws Exception;
    
    double getPointX(int index)throws IndexOutOfBoundsException;
    
    void setPointX(int index, double x)throws Exception;
    
    double getPointY(int index)throws IndexOutOfBoundsException;
    
    void setPointY(int index, double y)throws IndexOutOfBoundsException;
    
    void deletePoint(int index)throws Exception;
    
    void addPoint(FunctionPoint point)throws Exception;

    public void print();

    Object clone();
}