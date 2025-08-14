package al;

import java.io.File;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

class k extends j {
    public static boolean h(@NotNull File file) {
        Iterator it = j.g(file).iterator();
        while (true) {
            boolean z10 = true;
            while (true) {
                if (!it.hasNext()) {
                    return z10;
                }
                File file2 = (File) it.next();
                if (file2.delete() || !file2.exists()) {
                    if (z10) {
                    }
                }
                z10 = false;
            }
        }
    }

    @NotNull
    public static String i(@NotNull File file) {
        return s.b1(file.getName(), '.', "");
    }
}
