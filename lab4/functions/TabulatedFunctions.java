package functions;
import java.io.*;
//import java.util.StringTokenizer;
import java.lang.reflect.Constructor;

public final class TabulatedFunctions {
    private TabulatedFunctions(){}

    private static TabulatedFunctionFactory factory = new ArrayTabulatedFunction.ArrayTabulatedFunctionFactory();
    
    public static void setTabulatedFunctionFactory(TabulatedFunctionFactory newFactory) {
        factory = newFactory;
    }

    public static TabulatedFunction createTabulatedFunction(double leftX, double rightX, int pointsCount) {
    return factory.createTabulatedFunction(leftX, rightX, pointsCount);
    }

    public static TabulatedFunction createTabulatedFunction(double leftX, double rightX, double[] values) {
        return factory.createTabulatedFunction(leftX, rightX, values);
    }

    public static TabulatedFunction createTabulatedFunction(FunctionPoint[] points) {
        return factory.createTabulatedFunction(points);
    }



    public static TabulatedFunction createTabulatedFunction(Class<? extends TabulatedFunction> functionClass, double leftX, double rightX, int pointsCount) {
        try {
            Constructor<? extends TabulatedFunction> constructor = functionClass.getConstructor(double.class, double.class, int.class);
        return constructor.newInstance(leftX, rightX, pointsCount);
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot create function", e);
        }
    }

    public static TabulatedFunction createTabulatedFunction(Class<? extends TabulatedFunction> functionClass, double leftX, double rightX, double[] values) {
        try {
            Constructor<? extends TabulatedFunction> constructor = functionClass.getConstructor(double.class, double.class, double[].class);
        return constructor.newInstance(leftX, rightX, values);
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static TabulatedFunction createTabulatedFunction(Class<? extends TabulatedFunction> functionClass, FunctionPoint[] points) {
        try {
            Constructor<? extends TabulatedFunction> constructor = functionClass.getConstructor(FunctionPoint[].class);
        return constructor.newInstance((Object) points);
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot create", e);
        }
    }

    public static TabulatedFunction tabulate(Function function, double leftX, double rightX, int pointsCount){
        if (leftX >= rightX) {throw new IllegalArgumentException("Error:left border must be small then right");}
        if (pointsCount < 2) {throw new IllegalArgumentException("Error:points count must be small then 2");}

        TabulatedFunction tabFunc = createTabulatedFunction(leftX, rightX, pointsCount);
        double step = (rightX - leftX)/(pointsCount - 1);
        for(int i = 0; i < pointsCount; i++){
            double x = leftX + i*step;
            double y = function.getFunctionValue(x);
            tabFunc.setPointY(i, y);
        }
        return tabFunc;
    }

    public static TabulatedFunction tabulate(Class<? extends TabulatedFunction> functionClass, Function function, double leftX, double rightX, int pointsCount){
        if (leftX >= rightX) {throw new IllegalArgumentException("Error:left border must be small then right");}
        if (pointsCount < 2) {throw new IllegalArgumentException("Error:points count must be small then 2");}

        TabulatedFunction tabfunc = createTabulatedFunction(functionClass, leftX, rightX, pointsCount);
        double step = (rightX - leftX)/(pointsCount - 1);
        for(int i = 0; i < pointsCount; i++){
            double x = leftX + i*step;
            double y = function.getFunctionValue(x);
            tabfunc.setPointY(i, y);
        }

        return tabfunc;
    }







    public static void outputTabulatedFunction(TabulatedFunction function, OutputStream out){
        try (DataOutputStream o = new DataOutputStream(out)) {
            o.writeInt(function.getPointsCount());
            for (int i = 0; i < function.getPointsCount(); i++) {
                o.writeDouble(function.getPointX(i));
                o.writeDouble(function.getPointY(i));
            }
        } 
        catch (IOException e) {
            throw new RuntimeException("error output", e);
        }
    }

    public static TabulatedFunction inputTabulatedFunction(InputStream in){
        try(DataInputStream inp = new DataInputStream(in)){
            int pointsCount = inp.readInt();
            FunctionPoint[] points = new FunctionPoint[pointsCount];

            for(int i = 0; i < pointsCount; i++){
                double x = inp.readDouble();
                double y = inp.readDouble();
                points[i] = new FunctionPoint(x,y);
            }

            return new ArrayTabulatedFunction(points);
        }
        catch(IOException e){
            throw new RuntimeException("error input",e);
        }
    }

    public static void writeTabulatedFunction(TabulatedFunction function, Writer out){
        try(BufferedWriter wr = new BufferedWriter(out)){
            wr.write(function.getPointsCount()+ " ");
            for(int i = 0; i < function.getPointsCount(); i++){
                wr.write(" " + function.getPointX(i) + " " + function.getPointY(i));
            }
        //wr.flush();
        }
        catch(IOException e){
            throw new RuntimeException("error output", e);
        }
    }

    public static TabulatedFunction readTabulatedFunction(Reader in){
        try{
            StreamTokenizer tokzer = new StreamTokenizer(in);
            tokzer.parseNumbers();
            tokzer.nextToken();
            int pointsCount = (int) tokzer.nval;
            FunctionPoint[] points = new FunctionPoint[pointsCount];
            for(int i = 0; i < pointsCount; i++){
                tokzer.nextToken();
                double x = tokzer.nval;
                tokzer.nextToken();
                double y = tokzer.nval;
                points[i] = new FunctionPoint(x, y);
            }
            return new ArrayTabulatedFunction(points);
        }
        catch(IOException e){
            throw new RuntimeException("error input",e);
        }
    }
}