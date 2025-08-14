package i2;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

@RequiresApi
final class g implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    private final EditText f11672a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f11673b;

    /* renamed from: c  reason: collision with root package name */
    private e.C0072e f11674c;

    /* renamed from: d  reason: collision with root package name */
    private int f11675d = Integer.MAX_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f11676e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11677f;

    @RequiresApi
    private static class a extends e.C0072e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<EditText> f11678a;

        a(EditText editText) {
            this.f11678a = new WeakReference(editText);
        }

        public void b() {
            super.b();
            g.c(this.f11678a.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f11672a = editText;
        this.f11673b = z10;
        this.f11677f = true;
    }

    private e.C0072e a() {
        if (this.f11674c == null) {
            this.f11674c = new a(this.f11672a);
        }
        return this.f11674c;
    }

    static void c(@Nullable EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            e.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean e() {
        return !this.f11677f || (!this.f11673b && !e.h());
    }

    public void afterTextChanged(Editable editable) {
    }

    public boolean b() {
        return this.f11677f;
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void d(boolean z10) {
        if (this.f11677f != z10) {
            if (this.f11674c != null) {
                e.b().t(this.f11674c);
            }
            this.f11677f = z10;
            if (z10) {
                c(this.f11672a, e.b().d());
            }
        }
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (!this.f11672a.isInEditMode() && !e() && i11 <= i12 && (charSequence instanceof Spannable)) {
            int d10 = e.b().d();
            if (d10 != 0) {
                if (d10 == 1) {
                    e.b().r((Spannable) charSequence, i10, i10 + i12, this.f11675d, this.f11676e);
                    return;
                } else if (d10 != 3) {
                    return;
                }
            }
            e.b().s(a());
        }
    }
}
