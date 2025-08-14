package e8;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import gb.l4;
import java.lang.ref.WeakReference;
import m7.b;
import u7.c;
import y7.p;
import y7.t;
import y7.u;
import y7.x;
import y7.y;

public class g implements a {

    /* renamed from: a  reason: collision with root package name */
    private String f18426a;

    /* renamed from: b  reason: collision with root package name */
    private Snackbar f18427b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<View> f18428c;

    /* renamed from: d  reason: collision with root package name */
    private a f18429d;

    private enum a {
        TIMESTAMP,
        SHORTLY
    }

    public g(Resources resources, View view) {
        this.f18428c = new WeakReference<>(view);
        if (b.b(p.show_timestamp_in_ttr_notification)) {
            this.f18429d = a.TIMESTAMP;
            this.f18426a = resources.getString(y.lp_ttr_message_with_timestamp);
            return;
        }
        this.f18429d = a.SHORTLY;
        this.f18426a = resources.getString(y.lp_ttr_message_no_timestamp);
    }

    private String b(Context context, l4 l4Var) {
        boolean z10;
        if (l4Var != null) {
            StringBuilder sb2 = new StringBuilder();
            if (l4Var.f25736a > 0) {
                Resources resources = context.getResources();
                int i10 = x.lp_ttr_message_days;
                int i11 = l4Var.f25736a;
                sb2.append(resources.getQuantityString(i10, i11, new Object[]{Integer.valueOf(i11)}));
                z10 = true;
            } else {
                z10 = false;
            }
            if (l4Var.f25737b > 0) {
                Resources resources2 = context.getResources();
                int i12 = x.lp_ttr_message_hours;
                int i13 = l4Var.f25737b;
                sb2.append(resources2.getQuantityString(i12, i13, new Object[]{Integer.valueOf(i13)}));
                z10 = true;
            }
            if (l4Var.f25738c > 0) {
                Resources resources3 = context.getResources();
                int i14 = x.lp_ttr_message_minutes;
                int i15 = l4Var.f25738c;
                sb2.append(resources3.getQuantityString(i14, i15, new Object[]{Integer.valueOf(i15)}));
                z10 = true;
            }
            if (z10) {
                return String.format(this.f18426a, new Object[]{sb2});
            }
        }
        return null;
    }

    private void c(Context context) {
        Typeface typeface;
        String h10 = b.h(y.custom_font_name_non_conversation_feed);
        if (!TextUtils.isEmpty(h10)) {
            TextView textView = (TextView) this.f18427b.getView().findViewById(t.f18960f1);
            try {
                if (h10.toLowerCase().contains(".")) {
                    typeface = Typeface.createFromAsset(context.getAssets(), h10);
                } else {
                    typeface = Typeface.create(h10, 0);
                }
                textView.setTypeface(typeface);
            } catch (Exception e10) {
                c cVar = c.f17176a;
                cVar.q("TTRSnackBar", "applyCustomFont: Error setting custom font: " + h10, e10);
            }
        }
    }

    private void d(Context context, String str) {
        int g10 = b.g(u.ttr_duration);
        if (s9.a.a(context)) {
            g10 = b.g(u.snackbar_duration_for_accessibility);
        }
        View view = this.f18428c.get();
        if (view != null) {
            c cVar = c.f17176a;
            cVar.a("TTRSnackBar", "show TTR with message " + str);
            this.f18427b = Snackbar.make(view, (CharSequence) str, g10);
            c(context);
            ((TextView) this.f18427b.getView().findViewById(R.id.snackbar_text)).setMaxLines(100);
            if (!this.f18427b.isShown()) {
                this.f18427b.show();
            }
        }
    }

    public void a(Context context, Intent intent) {
        String str;
        if (this.f18429d == a.SHORTLY) {
            str = this.f18426a;
        } else {
            str = b(context, (l4) intent.getParcelableExtra("CONVERSATION_TTR_TIME"));
        }
        if (!TextUtils.isEmpty(str)) {
            d(context, str);
        }
    }

    public void hide() {
        Snackbar snackbar = this.f18427b;
        if (snackbar != null && snackbar.isShown()) {
            this.f18427b.dismiss();
        }
    }
}
