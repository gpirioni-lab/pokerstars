package androidx.emoji.widget;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.RequiresApi;
import g2.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

@RequiresApi
final class g implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    private final EditText f5337a;

    /* renamed from: b  reason: collision with root package name */
    private a.d f5338b;

    /* renamed from: c  reason: collision with root package name */
    private int f5339c = Integer.MAX_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private int f5340d = 0;

    private static class a extends a.d {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<EditText> f5341a;

        a(EditText editText) {
            this.f5341a = new WeakReference(editText);
        }

        public void b() {
            super.b();
            EditText editText = this.f5341a.get();
            if (editText != null && editText.isAttachedToWindow()) {
                Editable editableText = editText.getEditableText();
                int selectionStart = Selection.getSelectionStart(editableText);
                int selectionEnd = Selection.getSelectionEnd(editableText);
                g2.a.a().l(editableText);
                d.b(editableText, selectionStart, selectionEnd);
            }
        }
    }

    g(EditText editText) {
        this.f5337a = editText;
    }

    private a.d a() {
        if (this.f5338b == null) {
            this.f5338b = new a(this.f5337a);
        }
        return this.f5338b;
    }

    public void afterTextChanged(Editable editable) {
    }

    /* access modifiers changed from: package-private */
    public void b(int i10) {
        this.f5340d = i10;
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: package-private */
    public void c(int i10) {
        this.f5339c = i10;
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (!this.f5337a.isInEditMode() && i11 <= i12 && (charSequence instanceof Spannable)) {
            int c10 = g2.a.a().c();
            if (c10 != 0) {
                if (c10 == 1) {
                    g2.a.a().o((Spannable) charSequence, i10, i10 + i12, this.f5339c, this.f5340d);
                    return;
                } else if (c10 != 3) {
                    return;
                }
            }
            g2.a.a().p(a());
        }
    }
}
