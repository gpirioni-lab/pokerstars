package e8;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import s9.g;
import u7.c;
import y7.y;

public class f implements a {

    /* renamed from: j  reason: collision with root package name */
    private static final String f18416j = "f";

    /* renamed from: a  reason: collision with root package name */
    private final String f18417a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18418b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18419c;

    /* renamed from: d  reason: collision with root package name */
    private final String f18420d;

    /* renamed from: e  reason: collision with root package name */
    private final String f18421e;

    /* renamed from: f  reason: collision with root package name */
    private final String f18422f;

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<TextView> f18423g;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f18424h;

    /* renamed from: i  reason: collision with root package name */
    private Runnable f18425i = null;

    public f(Resources resources, TextView textView) {
        this.f18417a = resources.getString(y.lp_ttr_message_off_hours_message);
        this.f18418b = resources.getString(y.lp_ttr_message_off_hours_message_today);
        this.f18419c = resources.getString(y.lp_ttr_message_off_hours_message_tomorrow);
        this.f18422f = resources.getString(y.lp_ttr_message_off_hours_time_zone_id);
        this.f18420d = resources.getString(y.W0);
        this.f18421e = resources.getString(y.lp_date_format);
        this.f18423g = new WeakReference<>(textView);
        this.f18424h = new Handler();
    }

    private Runnable c() {
        if (this.f18425i == null) {
            this.f18425i = new e(this);
        }
        return this.f18425i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        TextView textView = this.f18423g.get();
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @NonNull
    private String e(long j10) {
        if (g.i(j10)) {
            String f10 = g.f(this.f18420d, 3, j10, this.f18422f);
            return String.format(this.f18418b, new Object[]{f10});
        } else if (g.j(j10)) {
            String f11 = g.f(this.f18420d, 3, j10, this.f18422f);
            return String.format(this.f18419c, new Object[]{f11});
        } else {
            String d10 = g.d(this.f18421e, 1, j10);
            String f12 = g.f(this.f18420d, 3, j10, this.f18422f);
            return String.format(this.f18417a, new Object[]{d10, f12});
        }
    }

    private void f(long j10, boolean z10) {
        TextView textView = this.f18423g.get();
        if (textView != null) {
            if (j10 == -1) {
                if (textView.getVisibility() == 0) {
                    textView.setVisibility(8);
                }
            } else if (textView.getVisibility() != 0 || z10) {
                String e10 = e(j10);
                c cVar = c.f17176a;
                String str = f18416j;
                cVar.a(str, "show off hours message: " + e10 + ", reShow = " + z10);
                long currentTimeMillis = j10 - System.currentTimeMillis();
                if (currentTimeMillis > 2147483647L) {
                    currentTimeMillis = -2;
                }
                textView.setText(e10);
                textView.setVisibility(0);
                this.f18424h.postDelayed(c(), currentTimeMillis);
            }
        }
    }

    public void a(Context context, Intent intent) {
        f(intent.getLongExtra("DELAY_TILL_WHEN", -1), intent.getBooleanExtra("DELAY_TILL_WHEN_CHANGED", false));
    }

    public void hide() {
        this.f18424h.removeCallbacks(c());
        TextView textView = this.f18423g.get();
        if (textView != null) {
            textView.setVisibility(8);
        }
    }
}
