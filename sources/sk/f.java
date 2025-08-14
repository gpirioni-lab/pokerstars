package sk;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.jetbrains.annotations.NotNull;
import xk.b;

class f {
    public static void a(@NotNull Throwable th2, @NotNull Throwable th3) {
        if (th2 != th3) {
            b.f40810a.a(th2, th3);
        }
    }

    @NotNull
    public static String b(@NotNull Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }
}
