import java.util.*; 
class Overloading
{
int a,b; 
Overloading()
{
System.out.println("Tinku is my dog");
}
Overloading (int p, int q)
{
a =p;
b =q;
System.out.println("parameterized constructor sum is" + (a+b));
}
public static void main(String args[])
{
   Overloading O = new Overloading();
   Overloading O1 = new Overloading(10,20);
 
}

}
