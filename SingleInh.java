import java.util.*; 

class base
{
public void basemsg()
{
System.out.println("This is a base class");
}
}
class Derived
{
public void Derivedmsg()
{
System.out.println("This a derived class");
}
}
class SingleInh
{
public static void main(String args[])
{
System.out.println("This is a Single inheritance class"); 
base b=new base();
b.basemsg();
}
}
