package i2;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f11651a;

    /* renamed from: b  reason: collision with root package name */
    private int f11652b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private int f11653c = 0;

    @RequiresApi
    /* renamed from: i2.a$a  reason: collision with other inner class name */
    private static class C0151a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final EditText f11654a;

        /* renamed from: b  reason: collision with root package name */
        private final g f11655b;

        C0151a(@NonNull EditText editText, boolean z10) {
            this.f11654a = editText;
            g gVar = new g(editText, z10);
            this.f11655b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(b.getInstance());
        }

        /* access modifiers changed from: package-private */
        public KeyListener a(@Nullable KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new e(keyListener);
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f11655b.b();
        }

        /* access modifiers changed from: package-private */
        public InputConnection c(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            if (inputConnection instanceof c) {
                return inputConnection;
            }
            return new c(this.f11654a, inputConnection, editorInfo);
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            this.f11655b.d(z10);
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public KeyListener a(@Nullable KeyListener keyListener) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public InputConnection c(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            throw null;
        }
    }

    public a(@NonNull EditText editText, boolean z10) {
        i.h(editText, "editText cannot be null");
        this.f11651a = new C0151a(editText, z10);
    }

    @Nullable
    public KeyListener a(@Nullable KeyListener keyListener) {
        return this.f11651a.a(keyListener);
    }

    public boolean b() {
        return this.f11651a.b();
    }

    @Nullable
    public InputConnection c(@Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f11651a.c(inputConnection, editorInfo);
    }

    public void d(boolean z10) {
        this.f11651a.d(z10);
    }
}
