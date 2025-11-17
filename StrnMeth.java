class StrnMeth
{
public static void main(String args[])
{
String s="Wel come";
//case conversion
System.out.println("UpperCase:"+ s.toUpperCase());
 System.out.println("LowerCase:"+ s.toLowerCase());
//whitespace removal
 System.out.println("Trimmed:" +s.trim());
//check start and end
System.out.println("Starts with 'l':"+s.startsWith("l")); 
System.out.println("Ends with 'e':"+s.endsWith("e"));
//character access
 System.out.println("charAt(0):"+s.charAt(0));
 System.out.println("charAt(4):"+s.charAt(4));
//index search
System.out.println("First index of 'e':"+s.indexOf('e'));
 System.out.println("last index of 'e':"+s.indexOf('e'));
//length of string 
System.out.println("length:"+s.length());
//replace
System.out.println("replace e_>y:"+s.replace("e","y"));
//substring 
System.out.println("Substring(0,4):"+s.substring(0,4));
//equals check
String s1="Welcome"; 
System.out.println("Equals:"+s.equals(s1)); 
System.out.println("equals ignore case:"+s.equalsIgnoreCase(s1));
//contains
System.out.println("contains ome:"+s.contains("ome"));
//empty 
String s2=" ";
System.out.println("Is empty string:"+s2.isEmpty());
//concat
System.out.println("concatation: " +s.concat("Java"));
}}
 
