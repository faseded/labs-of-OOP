package functions;
import java.io.Serializable;

public class FunctionPoint implements Serializable{
  private double x;
  private double y;
  
  public FunctionPoint(double x1, double y1){
    this.x = x1;
    this.y = y1;
  }

  public String toString(){
    return ("(" + x + "; " + y + ")");
  }

  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    FunctionPoint pp = (FunctionPoint) o;
    return Math.abs(pp.x - x) < 1e-10 && Math.abs(pp.y - y) < 1e-10;
  }

  public int hashCode() {
    long xBits = Double.doubleToLongBits(x);
    long yBits = Double.doubleToLongBits(y);
    
    int xHash = (int) (xBits ^ (xBits >>> 32));
    int yHash = (int) (yBits ^ (yBits >>> 32));
    
    return 17* xHash + yHash;
  }

  public Object clone() {
    return new FunctionPoint(x,y);
  }

  public FunctionPoint(FunctionPoint point){
    this.x = point.x;
    this.y = point.y;
  }

  public FunctionPoint(){
    this.x = this.y = 0;
  }
  
  public double getX(){
    return x;
  }

  public double getY(){
    return y;
  }

  public void setX(double n){
    this.x = n;
  }

  public void setY(double n){
    this.y = n;
  }
}