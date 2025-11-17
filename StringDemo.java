public class StringDemo {
    public static void main(String[] args) {
        System.out.println("=== String Class Methods ===");
        String str1 = "Hello";
        String str2 = "World";
        String str3 = "   Java Programming   ";
        System.out.println("Original String 1: " + str1);
        System.out.println("Original String 2: " + str2);
        System.out.println("Original String 3: '" + str3 + "'");
        System.out.println("Length of str1: " + str1.length());      
        System.out.println("Concatenated String: " + str1.concat(" ").concat(str2));
        System.out.println("Uppercase: " + str1.toUpperCase());
        System.out.println("Lowercase: " + str2.toLowerCase());
        System.out.println("Character at index 1 in str1: " + str1.charAt(1));
        System.out.println("Substring of str2 (1 to 4): " + str2.substring(1, 4));
        System.out.println("str1 equals 'HELLO': " + str1.equals("HELLO"));
        System.out.println("str1 equalsIgnoreCase 'HELLO': " + str1.equalsIgnoreCase("HELLO"));
        System.out.println("Trimmed str3: '" + str3.trim() + "'");
        System.out.println("Replace 'Java' with 'Python': " + str3.replace("Java", "Python").trim());
        System.out.println("\n=== StringBuffer Class Methods ===");
        StringBuffer sb = new StringBuffer("Java");
        System.out.println("Original StringBuffer: " + sb);
        sb.append(" Programming");
        System.out.println("After append: " + sb);
        sb.insert(5, "Language ");
        System.out.println("After insert: " + sb);
        sb.replace(5, 13, "is ");
        System.out.println("After replace: " + sb);
        sb.delete(5, 8);
        System.out.println("After delete: " + sb);
        sb.reverse();
        System.out.println("After reverse: " + sb);
        System.out.println("Capacity of StringBuffer: " + sb.capacity());
        System.out.println("Length of StringBuffer: " + sb.length());
    }
}



