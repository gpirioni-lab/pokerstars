package qn;

import org.jetbrains.annotations.NotNull;

final /* synthetic */ class j0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f45860a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f45860a;
    }

    public static final String b(@NotNull String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
