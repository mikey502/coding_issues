class Kushal
{
String name="BOLD"; Kushal()
{
System.out.println("KUSHAL IS BOLD");
}
void brave()
{
System.out.println("KUSHAL IS BRAVE");
}
}
class Anji extends Kushal
{
String name="BEST"; Anji()
{
super();
System.out.println("KUSHAL IS BEST");
}
void brave()
{
super.brave();
System.out.println("KUSHAL IS STRONG");
}
void display()
{
System.out.println(super.name);
//print name in Kushal class
 System.out.println(name);
//print name in Anji class
}
}
class Super
{
public static void main(String args[])
{
Anji  obj=new Anji(); obj.brave();
obj.display();
}
}
 
