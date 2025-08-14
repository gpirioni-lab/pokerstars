package androidx.emoji.widget;

import android.text.method.KeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f5321a;

    /* renamed from: b  reason: collision with root package name */
    private int f5322b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private int f5323c = 0;

    @RequiresApi
    /* renamed from: androidx.emoji.widget.a$a  reason: collision with other inner class name */
    private static class C0069a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final EditText f5324a;

        /* renamed from: b  reason: collision with root package name */
        private final g f5325b;

        C0069a(@NonNull EditText editText) {
            this.f5324a = editText;
            g gVar = new g(editText);
            this.f5325b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(b.getInstance());
        }

        /* access modifiers changed from: package-private */
        public KeyListener a(@NonNull KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            return new e(keyListener);
        }

        /* access modifiers changed from: package-private */
        public InputConnection b(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            if (inputConnection instanceof c) {
                return inputConnection;
            }
            return new c(this.f5324a, inputConnection, editorInfo);
        }

        /* access modifiers changed from: package-private */
        public void c(int i10) {
            this.f5325b.b(i10);
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
            this.f5325b.c(i10);
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        public KeyListener a(@NonNull KeyListener keyListener) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public InputConnection b(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void c(int i10) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
            throw null;
        }
    }

    public a(@NonNull EditText editText) {
        i.h(editText, "editText cannot be null");
        this.f5321a = new C0069a(editText);
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f5323c;
    }

    @NonNull
    public KeyListener b(@NonNull KeyListener keyListener) {
        i.h(keyListener, "keyListener cannot be null");
        return this.f5321a.a(keyListener);
    }

    public int c() {
        return this.f5322b;
    }

    @Nullable
    public InputConnection d(@Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f5321a.b(inputConnection, editorInfo);
    }

    /* access modifiers changed from: package-private */
    public void e(int i10) {
        this.f5323c = i10;
        this.f5321a.c(i10);
    }

    public void f(int i10) {
        i.e(i10, "maxEmojiCount should be greater than 0");
        this.f5322b = i10;
        this.f5321a.d(i10);
    }
}
