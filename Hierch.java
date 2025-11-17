class Pramod
{
void display()
{
System.out.println("THIS IS PRAMOD CLASS");
}
}
class Anji extends Pramod
{
void show()
{
System.out.println("THIS IS Anji CLASS");
}
}
class Kushal extends Pramod
{
void show1()
{
System.out.println("THIS IS Kushal CLASS");
}
}
class Hierch
{
public static void main(String args[])
{
System.out.println("This is a Hierch"); 
Anji l = new Anji(); l.display();
l.show();
Kushal a = new Kushal(); a.show1();
}
}
