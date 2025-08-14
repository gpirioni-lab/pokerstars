package androidx.emoji.widget;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import g2.a;

@RequiresApi
final class c extends InputConnectionWrapper {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f5329a;

    c(@NonNull TextView textView, @NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        super(inputConnection, false);
        this.f5329a = textView;
        a.a().q(editorInfo);
    }

    private Editable a() {
        return this.f5329a.getEditableText();
    }

    public boolean deleteSurroundingText(int i10, int i11) {
        if (a.d(this, a(), i10, i11, false) || super.deleteSurroundingText(i10, i11)) {
            return true;
        }
        return false;
    }

    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        if (a.d(this, a(), i10, i11, true) || super.deleteSurroundingTextInCodePoints(i10, i11)) {
            return true;
        }
        return false;
    }
}
