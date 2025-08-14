package androidx.emoji2.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.text.h;
import java.util.stream.IntStream;

class r implements Spannable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f5453a = false;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private Spannable f5454b;

    @RequiresApi
    private static class a {
        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        public boolean a(CharSequence charSequence) {
            return charSequence instanceof h;
        }
    }

    @RequiresApi
    static class c extends b {
        c() {
        }

        /* access modifiers changed from: package-private */
        public boolean a(CharSequence charSequence) {
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof h);
        }
    }

    r(@NonNull Spannable spannable) {
        this.f5454b = spannable;
    }

    private void a() {
        Spannable spannable = this.f5454b;
        if (!this.f5453a && c().a(spannable)) {
            this.f5454b = new SpannableString(spannable);
        }
        this.f5453a = true;
    }

    static b c() {
        if (Build.VERSION.SDK_INT < 28) {
            return new b();
        }
        return new c();
    }

    /* access modifiers changed from: package-private */
    public Spannable b() {
        return this.f5454b;
    }

    public char charAt(int i10) {
        return this.f5454b.charAt(i10);
    }

    @RequiresApi
    @NonNull
    public IntStream chars() {
        return a.a(this.f5454b);
    }

    @RequiresApi
    @NonNull
    public IntStream codePoints() {
        return a.b(this.f5454b);
    }

    public int getSpanEnd(Object obj) {
        return this.f5454b.getSpanEnd(obj);
    }

    public int getSpanFlags(Object obj) {
        return this.f5454b.getSpanFlags(obj);
    }

    public int getSpanStart(Object obj) {
        return this.f5454b.getSpanStart(obj);
    }

    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return this.f5454b.getSpans(i10, i11, cls);
    }

    public int length() {
        return this.f5454b.length();
    }

    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f5454b.nextSpanTransition(i10, i11, cls);
    }

    public void removeSpan(Object obj) {
        a();
        this.f5454b.removeSpan(obj);
    }

    public void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f5454b.setSpan(obj, i10, i11, i12);
    }

    @NonNull
    public CharSequence subSequence(int i10, int i11) {
        return this.f5454b.subSequence(i10, i11);
    }

    @NonNull
    public String toString() {
        return this.f5454b.toString();
    }

    r(@NonNull CharSequence charSequence) {
        this.f5454b = new SpannableString(charSequence);
    }
}
