import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecuteFramework {
    public static void main(String[] args) {
        long starttime = System.currentTimeMillis();//return the milliseconds from 1 january 1971

        //Below we doing manually all things like creation of thread calling thread & joining the thread
//        Thread thread[]=new Thread[9];
//    for(int i=1;i<10;i++){
//        int finalI = i;
//         thread[i-1]= new Thread(
//                ()->{
//                    long result = factorial(finalI);
//                    System.out.println(result);
//                }
//        );
//        thread[i-1].start();
//    }
//    for(Thread t:thread){
//        try{
//            t.join();
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//    }
//        System.out.println("Total time :"+(System.currentTimeMillis() - starttime));
//    }


        //here we use the ExecutorFramework and its

        ExecutorService executorService=Executors.newFixedThreadPool(2);

        for(int i=1;i<10;i++){
            int finali=i;

            executorService.submit(
                    () ->{
                        long result=factorial(finali);

                        System.out.println("Factorial of "+finali+":"+result);
                    }
            );
        }
        executorService.shutdown();//after shutdown we aren't able to submit another tasks it will throw the exception
        try {
            executorService.awaitTermination(10, TimeUnit.SECONDS);//returns boolean value
        }
        catch (InterruptedException e){
            throw new RuntimeException(e);
        }
        System.out.println("Time taken : "+(System.currentTimeMillis() - starttime));

    }

    private static long factorial(int j){
        try {
            Thread.sleep(1000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        long result = 1;
        for(int i=1;i<=j;i++){
            result *=i;
        }
        return result;
    }
}

//reference :-   https://www.youtube.com/watch?v=ip68xxgffC8