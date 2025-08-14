package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.j;
import i2.a;

class l {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final EditText f1338a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final a f1339b;

    l(@NonNull EditText editText) {
        this.f1338a = editText;
        this.f1339b = new a(editText, false);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public KeyListener a(@Nullable KeyListener keyListener) {
        if (b(keyListener)) {
            return this.f1339b.a(keyListener);
        }
        return keyListener;
    }

    /* access modifiers changed from: package-private */
    public boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        return this.f1339b.b();
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void d(@Nullable AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f1338a.getContext().obtainStyledAttributes(attributeSet, j.f8384g0, i10, 0);
        try {
            int i11 = j.f8454u0;
            boolean z10 = true;
            if (obtainStyledAttributes.hasValue(i11)) {
                z10 = obtainStyledAttributes.getBoolean(i11, true);
            }
            obtainStyledAttributes.recycle();
            f(z10);
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public InputConnection e(@Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        return this.f1339b.c(inputConnection, editorInfo);
    }

    /* access modifiers changed from: package-private */
    public void f(boolean z10) {
        this.f1339b.d(z10);
    }
}
