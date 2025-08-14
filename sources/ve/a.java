package ve;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import org.jetbrains.annotations.NotNull;
import sd.c;

public final class a extends LinkMovementMethod {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28549a;

    public a(@NotNull String str) {
        this.f28549a = str;
    }

    public boolean onTouchEvent(@NotNull TextView textView, @NotNull Spannable spannable, @NotNull MotionEvent motionEvent) {
        boolean z10;
        int action = motionEvent.getAction();
        if (action == 0 || action == 1) {
            float x10 = (motionEvent.getX() - ((float) textView.getTotalPaddingLeft())) + ((float) textView.getScrollX());
            int y10 = (((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y10), x10);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            boolean z11 = false;
            if (((float) (textView.getWidth() - textView.getCompoundPaddingRight())) < x10 + ((float) textView.getPaddingEnd())) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (clickableSpanArr.length == 0) {
                z11 = true;
            }
            if (!(!z11) || z10) {
                Selection.removeSelection(spannable);
            } else {
                if (motionEvent.getAction() == 1) {
                    sd.a.h(this.f28549a);
                    c.f28159a.B(((URLSpan) m.E(clickableSpanArr)).getURL());
                    ((ClickableSpan) m.E(clickableSpanArr)).onClick(textView);
                } else {
                    Selection.setSelection(spannable, spannable.getSpanStart(m.E(clickableSpanArr)), spannable.getSpanEnd(m.E(clickableSpanArr)));
                }
                return true;
            }
        }
        return Touch.onTouchEvent(textView, spannable, motionEvent);
    }
}
