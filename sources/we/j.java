package we;

import com.google.gson.JsonObject;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final j f28693a = new j();

    private j() {
    }

    public static final void a(String str, Throwable th2) throws AssertionError {
    }

    public static /* synthetic */ void b(String str, Throwable th2, int i10, Object obj) throws AssertionError {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        a(str, th2);
    }

    public static final boolean c(@NotNull JsonObject jsonObject, String str) throws AssertionError {
        if (jsonObject.size() != 0) {
            return true;
        }
        a("JsonObject is empty. " + str, (Throwable) null);
        return true;
    }

    public static final boolean d(String str, @NotNull Object... objArr) throws AssertionError {
        String str2;
        for (Object obj : objArr) {
            if (obj == null) {
                if (str != null) {
                    str2 = "object is null - " + str;
                } else {
                    str2 = "object is null";
                }
                return g(false, str2);
            }
        }
        return true;
    }

    public static final boolean e(@NotNull Object... objArr) throws AssertionError {
        return d((String) null, Arrays.copyOf(objArr, objArr.length));
    }

    public static final boolean f(boolean z10) throws AssertionError {
        return g(z10, "");
    }

    public static final boolean g(boolean z10, @NotNull String str) throws AssertionError {
        return z10;
    }
}
