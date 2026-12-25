// Q306: Hello world using method (return type void and with parameter)
// Topic: Methods

public class Q306 {

    public static void printMethod(String str, String str1) {
        // String str = "Java";
        // String str1 = "Hello World ";
        System.out.println(str1 + str);

    }

    public static void main(String[] args) {
        String str11 = "Hello World ";

        String str1 = "JAVA";
        printMethod(str1, str11);

        String str2 = "DSA";
        printMethod(str2, str11);

        String str3 = "BACKEND ENGINEERING";
        printMethod(str3, str11);

    }
}
