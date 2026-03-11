import functions.*;
import functions.basic.*;
import threads.*;

//import java.io.*;

public class prog { 
    public static void main(String[] s)throws Exception{
        
        TabulatedFunction tf = TabulatedFunctions.tabulate(new Cos(), 0, Math.PI, 11);
        System.out.println(tf.getClass());
        for(FunctionPoint p: tf){
            System.out.println(p);
        }





    } 
        
        
        
        
        /*ArrayTabulatedFunction func = new ArrayTabulatedFunction();
        try{
            func = new ArrayTabulatedFunction(-2.0, 2.0, 5);
            for (int i = 0; i < func.getPointsCount(); i++) {
                func.setPointY(i, func.getPointX(i) * func.getPointX(i));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        
        for (FunctionPoint p : func) {
            System.out.println(p);
        }
        
        LinkedListTabulatedFunction funcc = new LinkedListTabulatedFunction();
        try{
            funcc = new LinkedListTabulatedFunction(-2.0, 2.0, 5);
            for (int i = 0; i < funcc.getPointsCount(); i++) {
                funcc.setPointY(i, funcc.getPointX(i) * funcc.getPointX(i));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        for (FunctionPoint p : funcc) {
            System.out.println(p);
        }

        System.out.println("/////////////////2");


        Function f = new Cos();
        TabulatedFunction tf;

        tf = TabulatedFunctions.createTabulatedFunction(0,  Math.PI, 11);
        System.out.println(tf.getClass());
        for (FunctionPoint p : tf) {
            System.out.println(p);
        }

        tf = TabulatedFunctions.createTabulatedFunction(ArrayTabulatedFunction.class,0,  Math.PI, 11);
        System.out.println(tf.getClass());
        for (FunctionPoint p : tf) {
            System.out.println(p);
        }
        
        tf = TabulatedFunctions.tabulate(f, 0, Math.PI, 11);
        System.out.println(tf.getClass());
        for (FunctionPoint p : tf) {
            System.out.println(p);
        }
        
        TabulatedFunctions.setTabulatedFunctionFactory(new LinkedListTabulatedFunction.LinkedListTabulatedFunctionFactory());
        tf = TabulatedFunctions.tabulate(f, 0, Math.PI, 11);
        System.out.println(tf.getClass());
        
        TabulatedFunctions.setTabulatedFunctionFactory(new ArrayTabulatedFunction.ArrayTabulatedFunctionFactory());
        tf = TabulatedFunctions.tabulate(f, 0, Math.PI, 11);
        System.out.println(tf.getClass());
    
        System.out.println("/////////////////");
        TabulatedFunction fu;
        
        fu = TabulatedFunctions.createTabulatedFunction(
            ArrayTabulatedFunction.class, 0, 10, 3);
        System.out.println(fu.getClass());
        System.out.println(fu);
        
        fu = TabulatedFunctions.createTabulatedFunction(
            ArrayTabulatedFunction.class, 0, 10, new double[] {0, 10});
        System.out.println(fu.getClass());
        System.out.println(fu);
        
        fu = TabulatedFunctions.createTabulatedFunction(
            LinkedListTabulatedFunction.class,
            new FunctionPoint[] {
                new FunctionPoint(0, 0),
                new FunctionPoint(10, 10)
            }
        );
        System.out.println(fu.getClass());
        System.out.println(fu);
        
        f = TabulatedFunctions.tabulate(
            LinkedListTabulatedFunction.class, new Sin(), 0, Math.PI, 11);
        System.out.println(fu.getClass());
        System.out.println(fu); */
        
        
        
        
        
        
        
        
        
        
        
        
        /* 
        System.out.println("1");
        testIntegration();

        System.out.println("2");
        nonThread();

        System.out.println("3");
        simpleThreads();

        System.out.println("4");
        complicatedThreads();
    }


    private static void testIntegration(){
        Log func = new Log(4);
        double left = 3;
        double right = 7;
        double step = 1.0;

        double res = Functions.integrate(func, left, right,step);
        System.out.println(res);
    }

    public static void nonThread(){
        double base = 1 + Math.random()*9;
        Log func = new Log(base);  
        Task task = new Task();
        task.setFunction(func);
        task.setTaskCount(100);
        for ( int i = 0; i < task.getTaskCount(); i++){
            double left = Math.random()*100;
            double right = 100 + Math.random()*100;
            double step = Math.random();
            task.setLeft(left);
            task.setRight(right);
            task.setStep(step);
            System.out.printf("Source [%03d]: %.4f %.4f %.4f (base=%.4f)\n", i + 1, left, right, step, base);
            double res = Functions.integrate(func, left, right, step);
            System.out.println(res);
        }

    }

    public static void simpleThreads(){
        Task task = new Task();
        task.setTaskCount(100);

        Thread gen = new Thread(new SimpleGenerator(task));
        Thread intg = new Thread(new SimpleIntegrator(task));


        intg.start();
        gen.start();
        try {
            intg.join();
            gen.join();
            System.out.println("Оба потока завершили работу.");
        } catch (InterruptedException e) {
            System.out.println("Главный поток был прерван.");
            e.printStackTrace();
        }
    }

    public static void complicatedThreads() {
        Task task = new Task();
        task.setTaskCount(100);
        Semaphore sem = new Semaphore();

        Thread gen = new Thread(new Generator(task,sem));
        Thread intg = new Thread(new Integrator(task,sem));

        gen.start();
        intg.start();
        //gen.start();
        /*try {
         //   gen.interrupt();
            //intg.interrupt();
        }catch (InterruptedException e) {
            System.out.println("Главный поток был прерван");
            Thread.currentThread().interrupt();
        }*/




   

 /*   
    // Метод для тестирования интегрирования (Задание 1)
    private static void testIntegration() {
        Exp exp = new Exp();
        
        // Теоретическое значение интеграла exp(x) от 0 до 1
        double theoretical = Math.E - 1; // e^1 - e^0 = e - 1
        
        System.out.println("Интегрирование f(x) = e^x на отрезке [0, 1]");
        System.out.printf("Теоретическое значение: %.10f\n", theoretical);
        System.out.println("\nПоиск шага для точности 10^-7:");
        System.out.println("---------------------------------");
        
        double step = 0.1;
        double difference = 1.0;
        int iteration = 0;
        
        while (difference > 1e-7 && step > 1e-12 && iteration < 50) {
            double calculated = Functions.integrate(exp, 0.0, 1.0, step);
            difference = Math.abs(theoretical - calculated);
            System.out.printf("Шаг: %-12.10f, Вычислено: %-12.10f, Разница: %-12.10f\n",
                            step, calculated, difference);
            step /= 2.0;
            iteration++;
        }
        
        System.out.println("---------------------------------");
        System.out.printf("Достигнута точность 10^-7 при шаге: %.10f\n\n", step * 2);
    }
    
    // Метод nonThread() для Задания 2
    public static void nonThread() {
        // Создаем объект задания
        Task task = new Task();
        
        // Устанавливаем количество выполняемых заданий (минимум 100)
        int taskCount = 100;
        task.setTaskCount(taskCount);
        
        System.out.println("Количество заданий: " + taskCount);
        System.out.println("---------------------------------");
        
        // Цикл по количеству заданий
        for (int i = 0; i < task.getTaskCount(); i++) {
            
            // 1. Создаем логарифмическую функцию со случайным основанием от 1 до 10
            double base = 1 + Math.random() * 9; // [1, 10)
            Function logFunc = new Log(base);
            
            // 2. Устанавливаем параметры в объект задания
            task.setFunction(logFunc);
            
            // Левая граница: случайно от 0 до 100
            double left = Math.random() * 100;
            task.setLeft(left);
            
            // Правая граница: случайно от 100 до 200
            double right = 100 + Math.random() * 100;
            task.setRight(right);
            
            // Шаг дискретизации: случайно от 0 до 1
            double step = Math.random();
            task.setStep(step);
            
            // 3. Выводим сообщение "Source <левая> <правая> <шаг>"
            System.out.printf("Source [%03d]: %.4f %.4f %.4f (base=%.4f)\n", 
                            i + 1, left, right, step, base);
            
            try {
                // 4. Вычисляем значение интеграла для параметров из объекта задания
                double result = Functions.integrate(
                    task.getFunction(), 
                    task.getLeft(), 
                    task.getRight(), 
                    task.getStep()
                );
                
                // 5. Выводим сообщение "Result <левая> <правая> <шаг> <результат>"
                System.out.printf("Result [%03d]: %.4f %.4f %.4f %.8f\n", 
                                i + 1, left, right, step, result);
                
            } catch (IllegalArgumentException e) {
                // Если интервал выходит за область определения функции
                System.out.printf("Error  [%03d]: %s\n", i + 1, e.getMessage());
            } catch (Exception e) {
                // Другие ошибки
                System.out.printf("Error  [%03d]: %s\n", i + 1, e.getMessage());
            }
            
            // Разделитель между заданиями для читаемости
            if ((i + 1) % 10 == 0 && i + 1 < taskCount) {
                System.out.println("---------------------------------");
            }
        }
        
        System.out.println("\nВсе " + taskCount + " заданий выполнены последовательно.");
    }

     // Задание 3: Простая многопоточная версия
    public static void simpleThreads() {
        System.out.println("\n--- ЗАДАНИЕ 3: Простая многопоточная версия ---");
        
        threads.Task task = new threads.Task();
        task.setTaskCount(100); // количество заданий
        
        // Создаем и запускаем потоки
        Thread generator = new Thread(new threads.SimpleGenerator(task));
        Thread integrator = new Thread(new threads.SimpleIntegrator(task));
        
        System.out.println("Запуск потоков...");
        generator.start();
        integrator.start();
        
        try {
            // Ждем завершения потоков
            generator.join();
            integrator.join();
            System.out.println("Оба потока завершили работу.");
        } catch (InterruptedException e) {
            System.out.println("Главный поток был прерван.");
            e.printStackTrace();
        }
    }

    public static void complicatedThreads() {
        System.out.println("\n=== ЗАДАНИЕ 4: Улучшенная многопоточная версия (семафор) ===");
        
        // 1. Создаем объект задания
        Task task = new Task();
        
        // 2. Указываем количество выполняемых заданий (минимум 100)
        task.setTaskCount(100);
        System.out.println("Количество заданий: " + task.getTaskCount());
        
        // 3. Создаем семафор
        Semaphore semaphore = new Semaphore();
        
        // 4. Создаем потоки
        Generator generator = new Generator(task, semaphore);
        Integrator integrator = new Integrator(task, semaphore);
        
        // 5. Изменяем приоритеты потоков (эксперимент)
        generator.setPriority(Thread.MAX_PRIORITY);    // Высокий приоритет
        integrator.setPriority(Thread.MIN_PRIORITY);   // Низкий приоритет
        System.out.println("Приоритет Generator: " + generator.getPriority());
        System.out.println("Приоритет Integrator: " + integrator.getPriority());
        
        // 6. Запускаем потоки
        System.out.println("Запуск потоков...");
        generator.start();
        integrator.start();
        
        try {
            // 7. Основной поток ждет 50 миллисекунд
            Thread.sleep(50);
            
            // 8. Прерываем работу потоков
            System.out.println("\nПрерывание потоков через 50 мс...");
            generator.interrupt();
            integrator.interrupt();
            
            // 9. Ждем завершения потоков
            generator.join();
            integrator.join();
            
            System.out.println("\n=== Оба потока корректно завершены ===");
            
            // 10. Статистика
            System.out.println("Итоговая статистика:");
            System.out.println("- Планировалось заданий: " + task.getTaskCount());
            
        } catch (InterruptedException e) {
            System.out.println("Главный поток был прерван");
            Thread.currentThread().interrupt();
        }
    }

    
    



























/* 

        System.out.println("arrfunc");
        ArrayTabulatedFunction function = new ArrayTabulatedFunction();
        try{
            function = new ArrayTabulatedFunction(-2.0, 2.0, 5);
            for (int i = 0; i < function.getPointsCount(); i++) {
                function.setPointY(i, function.getPointX(i) * function.getPointX(i));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println(function.toString());


        System.out.println("listfunc");
        LinkedListTabulatedFunction func = new LinkedListTabulatedFunction();
        try{
            func = new LinkedListTabulatedFunction(-2.0, 2.0, 5);
            for (int i = 0; i < func.getPointsCount(); i++) {
                func.setPointY(i, func.getPointX(i) * func.getPointX(i));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println(func.toString());


        if(function.equals(func)){
            System.out.println("yes");
        }

        FunctionPoint pp1 = new FunctionPoint(0.0, 1.1);
        FunctionPoint pp2 = new FunctionPoint(-1.0, 2.0);
        FunctionPoint pp3 = new FunctionPoint(0.0, 1.1);

        System.out.println(pp1.toString());
        System.out.println(pp2.toString());
        System.out.println(pp3.toString());
        if(pp1.equals(pp2)){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }

        if(pp1.equals(pp3)){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }

        FunctionPoint pp4 = new FunctionPoint(3.0, 9.0);
        System.out.println(pp3.hashCode());
        System.out.println(pp4.hashCode());
        System.out.println(pp1.hashCode());

        int orighash = function.hashCode();
        System.out.println(orighash);
        //function.addPoint(pp4);
        System.out.println(function.toString());
        int newhash = function.hashCode();
        System.out.println(newhash);
        System.out.println(func.hashCode());

        ArrayTabulatedFunction newfunction = (ArrayTabulatedFunction) function.clone();
        LinkedListTabulatedFunction newfunc = (LinkedListTabulatedFunction) func.clone();
        System.out.println(newfunction);
        System.out.println(newfunc);
        function.setPoint(3, new FunctionPoint(1.1, 5.0));
        func.setPoint(3, new FunctionPoint(1.1, 5.0));
        //function.setPoint(3,pp4);
        //func.setPoint(3,pp4);
        System.out.println(function);
        System.out.println(func);
        System.out.println(newfunction);
        System.out.println(newfunc);
        



*/

        /* 
        Sin sin = new Sin();
        TabulatedFunction tabsin = TabulatedFunctions.tabulate(sin, 0, Math.PI, 10);
        FileWriter op = new FileWriter("TabExp.txt");
        TabulatedFunctions.writeTabulatedFunction(tabsin, op);

        FileReader ip = new FileReader("TabExp.txt");
        TabulatedFunction readfun = TabulatedFunctions.readTabulatedFunction(ip);

        for(int i=0; i <10; i++){
            System.out.println(readfun.getPoint(i) + " ");
        }

        Sin s1 = new Sin();
        Cos c1 = new Cos();

        TabulatedFunction tabsin = TabulatedFunctions.tabulate(s1, 0, Math.PI, 10);
        TabulatedFunction tabcos = TabulatedFunctions.tabulate(c1, 0, Math.PI, 10);
        for(double x = 0; x < Math.PI; x = x + 0.1){
            System.out.println(x + " " + s1.getFunctionValue(x) + " " + c1.getFunctionValue(x) + "|" + tabsin.getFunctionValue(x) + " " + tabcos.getFunctionValue(x));
        }
        System.out.println("-----------");

        Function f = Functions.sum(Functions.power(tabsin, 2), Functions.power(tabcos, 2));
        for(double x = 0; x < Math.PI; x = x + 0.1){
            System.out.println(f.getFunctionValue(x) + "|");
        }
        System.out.println("-----------.");

        Exp exp = new Exp();

        TabulatedFunction tabexp = TabulatedFunctions.tabulate(exp, 0, 10, 11);
        FileWriter outfexp = new FileWriter("sav.bin");
        TabulatedFunctions.writeTabulatedFunction(tabexp, outfexp);
        FileReader finexp = new FileReader("sav.bin");
        TabulatedFunction readexp = TabulatedFunctions.readTabulatedFunction(finexp);
        for(double x = 0; x < 10; x = x + 1){
            System.out.println(tabexp.getFunctionValue(x) + " " + readexp.getFunctionValue(x));
        }
        outfexp.close();
        finexp.close();

        System.out.println("-----------:");

        Log log = new Log(Math.E);
        TabulatedFunction tablog = TabulatedFunctions.tabulate(log, 0, 10, 11);
        FileOutputStream outflog = new FileOutputStream("sav.bin");
        TabulatedFunctions.outputTabulatedFunction(tablog, outflog);
        FileInputStream finlog = new FileInputStream("sav.bin");
        TabulatedFunction readlog = TabulatedFunctions.inputTabulatedFunction(finlog);
        outflog.close();
        finlog.close();
        for(double x = 0; x < 10; x = x + 1){
            System.out.println(tablog.getFunctionValue(x) + " " + readlog.getFunctionValue(x));
        }

        System.out.println("-----------exser");

        FileOutputStream seroutf1 = new FileOutputStream("logser1.ser");
        ObjectOutputStream oo = new ObjectOutputStream(seroutf1);
        oo.writeObject(tablog);

        FileInputStream serfin1 = new FileInputStream("logser1.ser");
        ObjectInputStream oi = new ObjectInputStream(serfin1);
        TabulatedFunction desl1 = (TabulatedFunction) oi.readObject();
        seroutf1.close();
        serfin1.close();
        for(int i = 0; i < desl1.getPointsCount(); i++){
            System.out.println((desl1.getPoint(i)).toString());
        }

        System.out.println("-----------answ");
        Sin q = new Sin();

    TabulatedFunction tasin = TabulatedFunctions.tabulate(q, 0, Math.PI, 10);
        FileOutputStream op = new FileOutputStream("sav.bin");
        TabulatedFunctions.outputTabulatedFunction(tasin, op);
        op.close();
        
        FileInputStream ip = new FileInputStream("sav.bin");
        TabulatedFunction readfunc = TabulatedFunctions.inputTabulatedFunction(ip);
        for (int i = 0; i < readfunc.getPointsCount(); i++){
            System.out.println(readfunc.getPoint(i) + "|");
        }
        ip.close();
*/
        /* 
        System.out.println("arrfunc with count");
        ArrayTabulatedFunction function = new ArrayTabulatedFunction();
        try{
            function = new ArrayTabulatedFunction(-2.0, 2.0, 5);
            for (int i = 0; i < function.getPointsCount(); i++) {
                function.setPointY(i, function.getPointX(i) * function.getPointX(i));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        function.print();

        System.out.println("lineinterpol ");
        //FunctionPoint[] ppoi = {3.4 }
        double[] xpoint = {-3.0, 0.1, 0.5, 2.0, 0.7, 2.4, 3.3, -4.0, 7.0};
        try {
            for (double x : xpoint) {
                double y = function.getFunctionValue(x);
                System.out.println("("+ x + ") = " + y);
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("setpoint 1: -3.0 0.5");
        try{
            function.setPoint(1, new FunctionPoint(-3.0, 5.0));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        function.print(); 

        System.out.println("setpoint 2: 1.1 1.2");
        try{
        function.setPoint(2, new FunctionPoint(1.0, 1.2));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        function.print();

        System.out.println("setpointY 2: 1.7");
        try{
        function.setPointY(2, 1.7);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        function.print();

        System.out.println("setpointX 2: -0.7");
        try{
            function.setPointX(2, -0.7);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        function.print();

        System.out.println("setpointX 2: 1.1");
        try{
            function.setPointX(2, 1.1);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        function.print();

        System.out.println("addpoint 1.5 2.3");
        try{
            function.addPoint(new FunctionPoint(1.5, 2.3));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        function.print();

        System.out.println("delpoint 3:");
        try{
            function.deletePoint(3);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        function.print();

        ArrayTabulatedFunction function2 = new ArrayTabulatedFunction();
        System.out.println("func with mass");
        try{
            double[] values = {0.0, -2.0, 3.5, -3.5, 1.0};
            //double [] v = {1.0, 3.4, 6.9};
            function2 = new ArrayTabulatedFunction(3.0, 10.0, values);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        function2.print();

        System.out.println("lineinterpol ");
        try{
            double[] x1point = {-3.0, 0.1, 1.5, 4.0, 0.7, 2.7, 3.3, -4.0, 7.0};
            for (double x : x1point) {
                double y = function2.getFunctionValue(x);
                System.out.println("("+ x + ") = " + y);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("----------------");

        System.out.println("listfunc with count");
        LinkedListTabulatedFunction func = new LinkedListTabulatedFunction();
        try{
            func = new LinkedListTabulatedFunction(-2.0, 2.0, 5);
            for (int i = 0; i < func.getPointsCount(); i++) {
                func.setPointY(i, func.getPointX(i) * func.getPointX(i));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        func.print();

        System.out.println("lineinterpol ");
        try {
            for (double x : xpoint) {
                double y = func.getFunctionValue(x);
                System.out.println("("+ x + ") = " + y);
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("setpoint 1: -3.0 0.5");
        try{
            func.setPoint(1, new FunctionPoint(-3.0, 5.0));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        func.print(); 

        System.out.println("setpoint 2: 1.0 1.2");
        try{
        func.setPoint(2, new FunctionPoint(1.0, 1.2));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        func.print();

        System.out.println("setpointY 2: 1.7");
        try{
        func.setPointY(2, 1.7);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        func.print();

        System.out.println("setpointX 2: -0.7");
        try{
            func.setPointX(2, -0.7);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        func.print();

        System.out.println("setpointX 2: 1.1");
        try{
            func.setPointX(2, 1.1);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        func.print();

        System.out.println("addpoint 1.5 2.3");
        try{
            func.addPoint(new FunctionPoint(1.5, 2.3));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        func.print();

        System.out.println("delpoint 3:");
        try{
            func.deletePoint(3);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        func.print();

        LinkedListTabulatedFunction func2 = new LinkedListTabulatedFunction();
        System.out.println("func with mass");
        try{
            double[] values = {0.0, -2.0, 3.5, -3.5, 1.0};
            //double [] v = {1.0, 3.4, 6.9};
            func2 = new LinkedListTabulatedFunction(3.0, 10.0, values);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        func2.print();

        System.out.println("lineinterpol ");
        try{
            double[] x1point = {-3.0, 0.1, 1.5, 4.0, 0.7, 2.7, 3.3, -4.0, 7.0};
            for (double x : x1point) {
                double y = func2.getFunctionValue(x);
                System.out.println("("+ x + ") = " + y);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }




    

    */

    
}
