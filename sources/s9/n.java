package s9;

import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Ls9/n;", "", "", "exception", "", "a", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n f27917a = new n();

    private n() {
    }

    @NotNull
    public final String a(@NotNull Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        stringWriter.write("\n");
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
