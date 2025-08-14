package s9;

import kotlin.Metadata;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import t9.a;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0007¨\u0006\n"}, d2 = {"Ls9/z;", "", "", "message", "", "a", "text", "b", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class z {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final z f27970a = new z();

    private z() {
    }

    public static final boolean a(String str) {
        return (str != null && s.W(str, "#md#", false, 2, (Object) null)) && s.W(str, "#/md#", false, 2, (Object) null);
    }

    public static final boolean b(@NotNull String str) {
        for (String matcher : (String[]) new Regex("\\s+").i(str, 0).toArray(new String[0])) {
            if (a.f28333h.matcher(matcher).matches()) {
                return true;
            }
        }
        return false;
    }
}
