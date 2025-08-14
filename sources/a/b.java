package a;

import org.jetbrains.annotations.NotNull;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final String f4a = "_COROUTINE";

    /* access modifiers changed from: private */
    public static final StackTraceElement b(Throwable th2, String str) {
        StackTraceElement stackTraceElement = th2.getStackTrace()[0];
        return new StackTraceElement(f4a + '.' + str, "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }
}
