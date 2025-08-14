package u7;

import android.util.Log;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000f"}, d2 = {"Lu7/a;", "Lu7/f;", "", "tag", "message", "", "exception", "", "v", "d", "i", "w", "e", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a implements f {
    public void d(@NotNull String str, @NotNull String str2, Throwable th2) {
        if (th2 != null) {
            Log.d(str, str2, th2);
        } else {
            Log.d(str, str2);
        }
    }

    public void e(@NotNull String str, @NotNull String str2, Throwable th2) {
        if (th2 != null) {
            Log.e(str, str2, th2);
        } else {
            Log.e(str, str2);
        }
    }

    public void i(@NotNull String str, @NotNull String str2, Throwable th2) {
        if (th2 != null) {
            Log.i(str, str2, th2);
        } else {
            Log.i(str, str2);
        }
    }

    public void v(@NotNull String str, @NotNull String str2, Throwable th2) {
        if (th2 != null) {
            Log.v(str, str2, th2);
        } else {
            Log.v(str, str2);
        }
    }

    public void w(@NotNull String str, @NotNull String str2, Throwable th2) {
        if (th2 != null) {
            Log.w(str, str2, th2);
        } else {
            Log.w(str, str2);
        }
    }
}
