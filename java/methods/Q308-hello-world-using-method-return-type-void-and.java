// Q308: Hello world using method (return type void and with parameter)
// Topic: Methods

public class Q308 {

    public static String printMethod(String str, String str1) {
        // String str = "Java";
        // String str1 = "Hello World ";
        // System.out.println(str1 + str);
        return str1 + str;

    }

    public static void main(String[] args) {
        String str11 = "Hello World ";

        String str1 = "JAVA";
        System.out.println(printMethod(str1, str11));

        String str2 = "DSA";
        System.out.println(printMethod(str2, str11));

        String str3 = "BACKEND ENGINEERING";
        System.out.println(printMethod(str3, str11));

    }
}
