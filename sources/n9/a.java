package n9;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import k9.f;
import k9.g;
import k9.h;
import u7.c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private Context f27133a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public PopupWindow f27134b;

    /* renamed from: c  reason: collision with root package name */
    private View f27135c;

    /* renamed from: d  reason: collision with root package name */
    private LayoutInflater f27136d;

    /* renamed from: e  reason: collision with root package name */
    private int f27137e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f27138f;

    /* renamed from: g  reason: collision with root package name */
    private Handler f27139g = new Handler(new C0394a());

    /* renamed from: n9.a$a  reason: collision with other inner class name */
    class C0394a implements Handler.Callback {
        C0394a() {
        }

        public boolean handleMessage(Message message) {
            if (message.what != 100 || a.this.f27134b == null || !a.this.f27134b.isShowing()) {
                return true;
            }
            a.this.f27134b.dismiss();
            return true;
        }
    }

    public a(Context context) {
        this.f27133a = context;
        this.f27134b = new PopupWindow(context);
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f27136d = layoutInflater;
        this.f27135c = layoutInflater.inflate(h.lpinfra_ui_tooltip_layout, (ViewGroup) null);
        this.f27137e = context.getResources().getInteger(g.lp_mic_tooltip_display_time_ms);
        this.f27138f = true;
    }

    public void b() {
        PopupWindow popupWindow = this.f27134b;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f27134b.dismiss();
        }
    }

    public void c(boolean z10) {
        c cVar = c.f17176a;
        cVar.a("TooltipWindow", "enable: " + z10);
        this.f27138f = z10;
    }

    public void d(View view, String str) {
        e(view, str, false);
    }

    public void e(View view, String str, boolean z10) {
        if (!this.f27138f) {
            c.f17176a.a("TooltipWindow", "showToolTip: tooltips disabled. Not showing.");
            return;
        }
        int[] iArr = new int[2];
        TextView textView = (TextView) this.f27135c.findViewById(f.lpui_tooltip_text);
        if (textView != null) {
            textView.setText(str);
        }
        this.f27134b.setHeight(-2);
        this.f27134b.setWidth(-2);
        this.f27134b.setOutsideTouchable(true);
        this.f27134b.setTouchable(true);
        this.f27134b.setBackgroundDrawable(new BitmapDrawable());
        this.f27134b.setContentView(this.f27135c);
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], view.getWidth() + i10, iArr[1] + view.getHeight());
        this.f27135c.measure(-2, -2);
        int measuredHeight = this.f27135c.getMeasuredHeight();
        int measuredWidth = this.f27135c.getMeasuredWidth();
        int i11 = rect.top - ((int) (((double) measuredHeight) * 1.5d));
        this.f27134b.showAtLocation(view, 0, rect.centerX() - (measuredWidth / 2), i11);
        if (!z10) {
            this.f27139g.sendEmptyMessageDelayed(100, (long) this.f27137e);
        }
    }
}
