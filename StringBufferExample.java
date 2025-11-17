class StringBufferExample
{
public static void main(String[] args)
{
// Create a StringBuffer object
StringBuffer sb = new StringBuffer("Hello");
// Append text 
sb.append(" World");
System.out.println("After append: " + sb); // Hello World
// Insert text 
sb.insert(5, ",");
System.out.println("After insert: " + sb); // Hello, World
// Replace part of the string 
sb.replace(7, 12, "Java");
System.out.println("After replace: " + sb); // Hello, Java
// Delete part of the string 
sb.delete(5, 6);
System.out.println("After delete: " + sb); // Hello Java
// Reverse the string 
sb.reverse();
System.out.println("After reverse: " + sb); // avaJ olleH
}
}
