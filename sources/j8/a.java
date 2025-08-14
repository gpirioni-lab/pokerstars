package j8;

import android.graphics.RectF;
import android.text.Layout;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, d2 = {"Lj8/a;", "Landroid/text/method/LinkMovementMethod;", "Landroid/widget/TextView;", "Landroid/view/MotionEvent;", "event", "", "b", "Landroid/text/Layout;", "", "line", "Landroid/graphics/RectF;", "a", "widget", "Landroid/text/Spannable;", "buffer", "onTouchEvent", "Lk8/a;", "Lk8/a;", "contextualActionBehavior", "<init>", "(Lk8/a;)V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class a extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    private final k8.a f18540a;

    public a(k8.a aVar) {
        this.f18540a = aVar;
    }

    private final RectF a(Layout layout, int i10) {
        RectF rectF = new RectF();
        rectF.left = layout.getLineLeft(i10);
        rectF.top = (float) layout.getLineTop(i10);
        rectF.right = layout.getLineLeft(i10) + layout.getLineWidth(i10);
        rectF.bottom = (float) layout.getLineBottom(i10);
        return rectF;
    }

    private final boolean b(TextView textView, MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        float totalPaddingLeft = x10 - ((float) textView.getTotalPaddingLeft());
        float totalPaddingTop = y10 - ((float) textView.getTotalPaddingTop());
        float scrollX = totalPaddingLeft + ((float) textView.getScrollX());
        float scrollY = totalPaddingTop + ((float) textView.getScrollY());
        return a(textView.getLayout(), textView.getLayout().getLineForVertical((int) scrollY)).contains(scrollX, scrollY);
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.CharSequence] */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.CharSequence] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.widget.TextView r4, @org.jetbrains.annotations.NotNull android.text.Spannable r5, @org.jetbrains.annotations.NotNull android.view.MotionEvent r6) {
        /*
            r3 = this;
            k8.a r0 = r3.f18540a
            if (r0 == 0) goto L_0x0009
            boolean r0 = r0.h()
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            r1 = 0
            if (r0 == 0) goto L_0x0022
            java.lang.CharSequence r0 = r4.getText()
            boolean r2 = r0 instanceof android.text.Spannable
            if (r2 == 0) goto L_0x0018
            r1 = r0
            android.text.Spannable r1 = (android.text.Spannable) r1
        L_0x0018:
            if (r1 == 0) goto L_0x001d
            android.text.Selection.removeSelection(r1)
        L_0x001d:
            boolean r4 = android.text.method.Touch.onTouchEvent(r4, r5, r6)
            goto L_0x0041
        L_0x0022:
            boolean r0 = r3.b(r4, r6)
            if (r0 == 0) goto L_0x002d
            boolean r4 = super.onTouchEvent(r4, r5, r6)
            goto L_0x0041
        L_0x002d:
            java.lang.CharSequence r0 = r4.getText()
            boolean r2 = r0 instanceof android.text.Spannable
            if (r2 == 0) goto L_0x0038
            r1 = r0
            android.text.Spannable r1 = (android.text.Spannable) r1
        L_0x0038:
            if (r1 == 0) goto L_0x003d
            android.text.Selection.removeSelection(r1)
        L_0x003d:
            boolean r4 = android.text.method.Touch.onTouchEvent(r4, r5, r6)
        L_0x0041:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j8.a.onTouchEvent(android.widget.TextView, android.text.Spannable, android.view.MotionEvent):boolean");
    }
}
