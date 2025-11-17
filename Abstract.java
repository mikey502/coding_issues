abstract class Anji
{
abstract void display();
}
class Pramod extends Anji
{
void display()
{
System.out.println("Pramod");
}
}
class Abstract
{
public static void main(String[]args)
{
Anji r = new Pramod(); r.display(); System.out.println("HI THIS YOU FRIEND");
}
}