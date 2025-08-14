package androidx.emoji.widget;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.widget.TextView;
import androidx.core.widget.t;

public class EmojiTextView extends TextView {

    /* renamed from: a  reason: collision with root package name */
    private f f5319a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5320b;

    public EmojiTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        if (!this.f5320b) {
            this.f5320b = true;
            getEmojiTextViewHelper().c();
        }
    }

    private f getEmojiTextViewHelper() {
        if (this.f5319a == null) {
            this.f5319a = new f(this);
        }
        return this.f5319a;
    }

    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().b(z10);
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(t.s(this, callback));
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }
}
