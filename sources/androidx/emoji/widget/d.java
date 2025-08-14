package androidx.emoji.widget;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import g2.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

@RequiresApi
final class d implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f5330a;

    /* renamed from: b  reason: collision with root package name */
    private a.d f5331b;

    private static class a extends a.d {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<TextView> f5332a;

        a(TextView textView) {
            this.f5332a = new WeakReference(textView);
        }

        public void b() {
            super.b();
            TextView textView = this.f5332a.get();
            if (textView != null && textView.isAttachedToWindow()) {
                CharSequence l10 = g2.a.a().l(textView.getText());
                int selectionStart = Selection.getSelectionStart(l10);
                int selectionEnd = Selection.getSelectionEnd(l10);
                textView.setText(l10);
                if (l10 instanceof Spannable) {
                    d.b((Spannable) l10, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(@NonNull TextView textView) {
        this.f5330a = textView;
    }

    private a.d a() {
        if (this.f5331b == null) {
            this.f5331b = new a(this.f5330a);
        }
        return this.f5331b;
    }

    static void b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.f5330a.isInEditMode()) {
            return charSequence;
        }
        int c10 = g2.a.a().c();
        if (c10 != 0) {
            boolean z10 = true;
            if (c10 == 1) {
                if (i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.f5330a.getText()) {
                    z10 = false;
                }
                if (!z10 || charSequence == null) {
                    return charSequence;
                }
                if (!(i10 == 0 && i11 == charSequence.length())) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return g2.a.a().m(charSequence, 0, charSequence.length());
            } else if (c10 != 3) {
                return charSequence;
            }
        }
        g2.a.a().p(a());
        return charSequence;
    }
}
