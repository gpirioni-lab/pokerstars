package we;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class d1 extends LinkMovementMethod {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28644a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final d1 f28645b = new d1();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d1 a() {
            return d1.f28645b;
        }
    }

    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action;
        boolean onTouchEvent = super.onTouchEvent(textView, spannable, motionEvent);
        if (!(motionEvent == null || (action = motionEvent.getAction()) == 0 || action == 2 || spannable == null)) {
            Selection.removeSelection(spannable);
        }
        return onTouchEvent;
    }
}
