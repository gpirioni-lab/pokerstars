package androidx.emoji.widget;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.RequiresApi;
import g2.a;

@RequiresApi
final class e implements KeyListener {

    /* renamed from: a  reason: collision with root package name */
    private final KeyListener f5333a;

    e(KeyListener keyListener) {
        this.f5333a = keyListener;
    }

    public void clearMetaKeyState(View view, Editable editable, int i10) {
        this.f5333a.clearMetaKeyState(view, editable, i10);
    }

    public int getInputType() {
        return this.f5333a.getInputType();
    }

    public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        if (a.e(editable, i10, keyEvent) || this.f5333a.onKeyDown(view, editable, i10, keyEvent)) {
            return true;
        }
        return false;
    }

    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f5333a.onKeyOther(view, editable, keyEvent);
    }

    public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f5333a.onKeyUp(view, editable, i10, keyEvent);
    }
}
