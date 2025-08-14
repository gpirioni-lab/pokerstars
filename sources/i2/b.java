package i2;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.emoji2.text.n;

final class b extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f11656a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static volatile Editable.Factory f11657b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f11658c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f11658c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f11657b == null) {
            synchronized (f11656a) {
                if (f11657b == null) {
                    f11657b = new b();
                }
            }
        }
        return f11657b;
    }

    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f11658c;
        if (cls != null) {
            return n.c(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
