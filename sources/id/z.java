package id;

import android.view.MotionEvent;
import android.view.View;
import com.plaid.internal.qc;

public final /* synthetic */ class z implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qc f26243a;

    public /* synthetic */ z(qc qcVar) {
        this.f26243a = qcVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return qc.a(this.f26243a, view, motionEvent);
    }
}
