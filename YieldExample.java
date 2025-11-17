import java.lang.Thread
class YieldExample extends Thread{
 public void run(){
  for (int i=0;i<5;i++){
   System.out.println(Thread.currentThread().getName()+"is running");
   //Hinting the schedular to yield
    Thread.yield();
}
}
public static void main(String[]args){
  YieldExample thread1=new YieldExample();
  YieldExample thread2=new YieldExample();
  
thread1.setName("aditya");
thread2.setName("University");
 thread1.start();
 thread2.start();
}
}