import java.util.*; 
class Base{
void display()
{
System.out.println("This is Base class");
}
}
class Intermediate extends Base
{
void show()
{
System.out.println("This is Intermediate class");
}
}
class Child extends Intermediate
{
void derive()
{
System.out.println("This is derive class");
}
}
class MultiLevel
{
public static void main(String a[])
{
System.out.println("This is Multilevel Inheritance"); Child ch = new Child();
ch.display();
ch.show();
ch.derive();
}
}
