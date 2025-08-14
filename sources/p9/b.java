package p9;

public class b {
    public static String a(String str, String str2) {
        String str3;
        String str4;
        if (str == null || str2.startsWith("http")) {
            return str2;
        }
        if (str2.startsWith("/")) {
            str3 = "";
        } else {
            str3 = "/";
        }
        if (str.indexOf("/", 8) > -1) {
            str4 = str3 + str.substring(0, str.indexOf("/", 8));
        } else {
            str4 = str3 + str;
        }
        return str4 + str2;
    }
}
