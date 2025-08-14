package androidx.emoji.widget;

import android.content.Context;
import android.inputmethodservice.ExtractEditText;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.Nullable;
import androidx.core.widget.t;
import h2.a;

public class EmojiExtractEditText extends ExtractEditText {

    /* renamed from: a  reason: collision with root package name */
    private a f5317a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5318b;

    public EmojiExtractEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet, 16842862, 0);
    }

    private void a(@Nullable AttributeSet attributeSet, int i10, int i11) {
        if (!this.f5318b) {
            this.f5318b = true;
            setMaxEmojiCount(new a(this, attributeSet, i10, i11).a());
            setKeyListener(super.getKeyListener());
        }
    }

    private a getEmojiEditTextHelper() {
        if (this.f5317a == null) {
            this.f5317a = new a(this);
        }
        return this.f5317a;
    }

    public int getEmojiReplaceStrategy() {
        return getEmojiEditTextHelper().a();
    }

    public int getMaxEmojiCount() {
        return getEmojiEditTextHelper().c();
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return getEmojiEditTextHelper().d(super.onCreateInputConnection(editorInfo), editorInfo);
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(t.s(this, callback));
    }

    public void setEmojiReplaceStrategy(int i10) {
        getEmojiEditTextHelper().e(i10);
    }

    public void setKeyListener(@Nullable KeyListener keyListener) {
        if (keyListener != null) {
            keyListener = getEmojiEditTextHelper().b(keyListener);
        }
        super.setKeyListener(keyListener);
    }

    public void setMaxEmojiCount(int i10) {
        getEmojiEditTextHelper().f(i10);
    }
}
