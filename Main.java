import java.lang.Thread;
public class Main 
{ 
	public static void main(String[] args) {
     Thread t = new Thread();
     System.out.println("the thread name:"+t.getName());
     Thread t1 = new Thread("MCA");
     System.out.println("the thread name:"+t1.getName());
     
     
	}
}