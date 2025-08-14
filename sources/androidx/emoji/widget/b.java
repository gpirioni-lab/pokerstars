package androidx.emoji.widget;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

final class b extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f5326a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static volatile Editable.Factory f5327b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f5328c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f5328c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f5327b == null) {
            synchronized (f5326a) {
                if (f5327b == null) {
                    f5327b = new b();
                }
            }
        }
        return f5327b;
    }

    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f5328c;
        if (cls != null) {
            return i.c(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
