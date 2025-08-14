package we;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sf.e;

public class q1 implements View.OnTouchListener {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f28765c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final int f28766d = e.u(40);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final int f28767e = e.u(70);

    /* renamed from: a  reason: collision with root package name */
    private final Context f28768a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final GestureDetector f28769b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        public boolean onDown(@NotNull MotionEvent motionEvent) {
            return true;
        }

        public boolean onFling(MotionEvent motionEvent, @NotNull MotionEvent motionEvent2, float f10, float f11) {
            float f12;
            float f13 = 0.0f;
            if (motionEvent != null) {
                f12 = motionEvent.getY();
            } else {
                f12 = 0.0f;
            }
            if (motionEvent != null) {
                f13 = motionEvent.getX();
            }
            if (f13 - motionEvent2.getX() > ((float) q1.f28766d) && Math.abs(f10) > ((float) q1.f28767e)) {
                return true;
            }
            if (motionEvent2.getX() - f13 > ((float) q1.f28766d) && Math.abs(f10) > ((float) q1.f28767e)) {
                return true;
            }
            if (f12 - motionEvent2.getY() > ((float) q1.f28766d) && Math.abs(f11) > ((float) q1.f28767e)) {
                q1.this.d();
                return true;
            } else if (motionEvent2.getY() - f12 <= ((float) q1.f28766d) || Math.abs(f11) <= ((float) q1.f28767e)) {
                return false;
            } else {
                q1.this.c();
                return true;
            }
        }
    }

    public q1(Context context) {
        this.f28768a = context;
        this.f28769b = new GestureDetector(context, new b());
    }

    public void c() {
        throw null;
    }

    public void d() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            return this.f28769b.onTouchEvent(motionEvent);
        }
        return false;
    }
}
