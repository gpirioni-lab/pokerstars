package a6;

import android.content.Context;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import r5.l;
import u5.v;

public final class c<T> implements l<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final l<?> f380b = new c();

    private c() {
    }

    @NonNull
    public static <T> c<T> c() {
        return (c) f380b;
    }

    @NonNull
    public v<T> a(@NonNull Context context, @NonNull v<T> vVar, int i10, int i11) {
        return vVar;
    }

    public void b(@NonNull MessageDigest messageDigest) {
    }
}
