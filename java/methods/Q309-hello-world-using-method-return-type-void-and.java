// Q309: Hello world using method (return type void and with parameter)
// Topic: Methods

public class Q309 {

    public static String printMethod(String str, String str1) {
        // String str = "Java";
        // String str1 = "Hello World ";
        // System.out.println(str1 + str);
        return str1 + str;

    }

    public static void main(String[] args) {
        String str11 = "Hello World ";

        String str1 = "JAVA";
        String s1 = printMethod(str1, str11);
        System.out.println(s1);

        String str2 = "DSA";
        String s2 = printMethod(str2, str11);
        System.out.println(s2);

        String str3 = "BACKEND ENGINEERING";
        String s3 = printMethod(str3, str11);
        System.out.println(s3);

    }
}
