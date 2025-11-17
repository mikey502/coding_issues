// Creating a package program 
package mypack;
public class Hello
{
public void display()
{
System.out.println("hello Friends");
}
}

//program for demonstrate packages 
import mypack.Hello;
class PackageTest
{
public static void main(String args[])
{
System.out.println("Packages"); 
Hello h = new Hello(); 
h.display();
}
}
