package l9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.TimeUnit;
import k9.d;
import k9.f;
import k9.i;
import s9.g;

public abstract class b extends RecyclerView.f0 implements Runnable {

    /* renamed from: i  reason: collision with root package name */
    private static final long f26478i = TimeUnit.MINUTES.toMillis(21);

    /* renamed from: j  reason: collision with root package name */
    private static final long f26479j = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: k  reason: collision with root package name */
    private static Linkify.TransformFilter f26480k = new q9.a();

    /* renamed from: l  reason: collision with root package name */
    private static Linkify.MatchFilter f26481l = new q9.c();

    /* renamed from: m  reason: collision with root package name */
    private static Linkify.MatchFilter f26482m = new q9.b();

    /* renamed from: d  reason: collision with root package name */
    protected TextView f26483d;

    /* renamed from: e  reason: collision with root package name */
    protected TextView f26484e;

    /* renamed from: f  reason: collision with root package name */
    protected long f26485f;

    /* renamed from: g  reason: collision with root package name */
    private C0386b f26486g;

    /* renamed from: h  reason: collision with root package name */
    private c f26487h;

    class a extends View.AccessibilityDelegate {
        a() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setAccessibilityFocused(false);
        }
    }

    /* renamed from: l9.b$b  reason: collision with other inner class name */
    public enum C0386b {
        URL,
        PHONE,
        EMAIL,
        NAVIGATION
    }

    public interface c {
        void A(Runnable runnable);

        void p(int i10);

        void v(long j10, Runnable runnable);
    }

    public b(View view) {
        super(view);
        this.f26483d = (TextView) view.findViewById(f.lpui_message_text);
        this.f26484e = (TextView) view.findViewById(f.lpui_message_timestamp);
        N();
    }

    private void R(long j10, Runnable runnable) {
        c cVar = this.f26487h;
        if (cVar != null) {
            cVar.v(j10, runnable);
        }
    }

    private void n(Runnable runnable) {
        c cVar = this.f26487h;
        if (cVar != null) {
            cVar.A(runnable);
        }
    }

    public void A() {
    }

    /* access modifiers changed from: protected */
    public void B() {
        CharSequence text = this.f26483d.getText();
        if (text instanceof Spannable) {
            Spannable spannable = (Spannable) text;
            URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
            if (uRLSpanArr != null) {
                for (URLSpan removeSpan : uRLSpanArr) {
                    spannable.removeSpan(removeSpan);
                }
            }
        }
    }

    public void C(String str) {
        this.itemView.setContentDescription(str);
        this.itemView.setAccessibilityDelegate(new a());
    }

    public void D(View.OnClickListener onClickListener) {
        this.itemView.setClickable(true);
        onClickListener.onClick(this.itemView);
    }

    public boolean E(View.OnLongClickListener onLongClickListener) {
        this.itemView.setLongClickable(true);
        return onLongClickListener.onLongClick(this.itemView);
    }

    /* access modifiers changed from: protected */
    public void G(View.OnClickListener onClickListener) {
        this.f26483d.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: protected */
    public void H(View.OnLongClickListener onLongClickListener) {
        this.f26483d.setOnLongClickListener(onLongClickListener);
    }

    public void I(String str) {
        if (!p9.c.b(str)) {
            this.f26483d.setText(str);
        } else if (Build.VERSION.SDK_INT >= 24) {
            this.f26483d.setText(Html.fromHtml(str, 0));
        } else {
            this.f26483d.setText(Html.fromHtml(str));
        }
    }

    public void J(View.OnClickListener onClickListener) {
        this.itemView.setClickable(true);
        this.itemView.setOnClickListener(onClickListener);
    }

    public void K(View.OnLongClickListener onLongClickListener) {
        this.itemView.setLongClickable(true);
        this.itemView.setOnLongClickListener(onLongClickListener);
    }

    public void L(c cVar) {
        this.f26487h = cVar;
    }

    public final void M(long j10) {
        this.f26485f = j10;
        z();
    }

    /* access modifiers changed from: protected */
    public void N() {
        if (this.f26484e == null) {
            return;
        }
        if (v()) {
            this.f26484e.setVisibility(0);
            this.f26484e.setTextSize(m7.b.f(d.lp_timestamps_font_size, 2));
            return;
        }
        this.f26484e.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public boolean O() {
        boolean b10 = m7.b.b(k9.b.f26327f);
        if (!v() || b10 || Math.abs(System.currentTimeMillis() - this.f26485f) >= f26478i) {
            return false;
        }
        return true;
    }

    public void P() {
        n(this);
        this.f26487h = null;
    }

    public abstract void Q();

    /* access modifiers changed from: protected */
    public Context getContext() {
        return this.itemView.getContext();
    }

    public void m(Bundle bundle, n8.d dVar) {
        String string = bundle.getString("EXTRA_MESSAGE_TEXT", (String) null);
        if (!TextUtils.isEmpty(string)) {
            I(string);
            Q();
        }
    }

    /* access modifiers changed from: protected */
    public void o() {
        CharSequence text = this.f26483d.getText();
        if (text instanceof Spannable) {
            Selection.removeSelection((Spannable) text);
        }
    }

    public C0386b p() {
        return this.f26486g;
    }

    public String q() {
        return this.f26483d.getText().toString();
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"StringFormatMatches"})
    public String r(long j10) {
        if (!m7.b.b(k9.b.f26327f)) {
            long currentTimeMillis = System.currentTimeMillis() - j10;
            if (currentTimeMillis < 60000) {
                return this.itemView.getContext().getString(i.lp_message_time_now);
            }
            if (currentTimeMillis < 1200000) {
                return String.format(this.itemView.getContext().getString(i.lp_message_time_min_ago), new Object[]{Long.valueOf(currentTimeMillis / 60000)});
            }
        }
        return g.e(this.itemView.getContext().getString(i.f26339n), 3, j10);
    }

    public void run() {
        c cVar = this.f26487h;
        if (cVar != null) {
            cVar.p(getAdapterPosition());
            if (O()) {
                R(t().longValue(), this);
            }
        }
    }

    /* access modifiers changed from: protected */
    public int s() {
        return p9.a.a(this.f26485f);
    }

    public Long t() {
        return Long.valueOf(f26479j);
    }

    /* access modifiers changed from: protected */
    public boolean u() {
        return !m7.b.b(k9.b.lp_enable_read_receipts);
    }

    /* access modifiers changed from: protected */
    public boolean v() {
        return m7.b.b(k9.b.lp_enable_timestamps);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00cc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean w(android.widget.TextView r15) {
        /*
            r14 = this;
            android.content.Context r0 = r15.getContext()
            int r1 = k9.i.lp_bubble_phone_links_regex
            java.lang.String r0 = r0.getString(r1)
            android.content.Context r1 = r15.getContext()
            int r2 = k9.i.lp_bubble_url_links_regex
            java.lang.String r1 = r1.getString(r2)
            android.content.Context r2 = r15.getContext()
            int r3 = k9.i.lp_bubble_email_links_regex
            java.lang.String r2 = r2.getString(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r4 = "tel:"
            r5 = 0
            r6 = 1
            r7 = 0
            if (r3 != 0) goto L_0x0040
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.CharSequence r3 = r15.getText()
            android.text.Spannable r3 = (android.text.Spannable) r3
            android.text.util.Linkify$TransformFilter r8 = f26480k
            boolean r0 = androidx.core.text.util.e.c(r3, r0, r4, r5, r8)
            if (r0 == 0) goto L_0x0057
            l9.b$b r0 = l9.b.C0386b.PHONE
            r14.f26486g = r0
            goto L_0x0056
        L_0x0040:
            java.lang.CharSequence r0 = r15.getText()
            android.text.Spannable r0 = (android.text.Spannable) r0
            java.util.regex.Pattern r3 = android.util.Patterns.PHONE
            android.text.util.Linkify$MatchFilter r8 = f26482m
            android.text.util.Linkify$TransformFilter r9 = f26480k
            boolean r0 = androidx.core.text.util.e.c(r0, r3, r4, r8, r9)
            if (r0 == 0) goto L_0x0057
            l9.b$b r0 = l9.b.C0386b.PHONE
            r14.f26486g = r0
        L_0x0056:
            r7 = 1
        L_0x0057:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L_0x0076
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r1)
            java.lang.CharSequence r1 = r15.getText()
            android.text.Spannable r1 = (android.text.Spannable) r1
            android.text.util.Linkify$MatchFilter r3 = f26481l
            android.text.util.Linkify$TransformFilter r4 = f26480k
            boolean r0 = androidx.core.text.util.e.c(r1, r0, r5, r3, r4)
            if (r0 == 0) goto L_0x0096
            l9.b$b r0 = l9.b.C0386b.URL
            r14.f26486g = r0
            goto L_0x0095
        L_0x0076:
            java.lang.CharSequence r0 = r15.getText()
            r8 = r0
            android.text.Spannable r8 = (android.text.Spannable) r8
            java.util.regex.Pattern r9 = t9.a.f28333h
            java.lang.String r0 = "https://"
            java.lang.String[] r11 = new java.lang.String[]{r0}
            android.text.util.Linkify$MatchFilter r12 = f26481l
            android.text.util.Linkify$TransformFilter r13 = f26480k
            java.lang.String r10 = "http://"
            boolean r0 = androidx.core.text.util.e.d(r8, r9, r10, r11, r12, r13)
            if (r0 == 0) goto L_0x0096
            l9.b$b r0 = l9.b.C0386b.URL
            r14.f26486g = r0
        L_0x0095:
            r7 = 1
        L_0x0096:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r1 = "mailto:"
            if (r0 != 0) goto L_0x00b5
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r2)
            java.lang.CharSequence r2 = r15.getText()
            android.text.Spannable r2 = (android.text.Spannable) r2
            android.text.util.Linkify$TransformFilter r3 = f26480k
            boolean r0 = androidx.core.text.util.e.c(r2, r0, r1, r5, r3)
            if (r0 == 0) goto L_0x00ca
            l9.b$b r0 = l9.b.C0386b.EMAIL
            r14.f26486g = r0
            goto L_0x00c9
        L_0x00b5:
            java.lang.CharSequence r0 = r15.getText()
            android.text.Spannable r0 = (android.text.Spannable) r0
            java.util.regex.Pattern r2 = android.util.Patterns.EMAIL_ADDRESS
            android.text.util.Linkify$TransformFilter r3 = f26480k
            boolean r0 = androidx.core.text.util.e.c(r0, r2, r1, r5, r3)
            if (r0 == 0) goto L_0x00ca
            l9.b$b r0 = l9.b.C0386b.EMAIL
            r14.f26486g = r0
        L_0x00c9:
            r7 = 1
        L_0x00ca:
            if (r7 != 0) goto L_0x00ef
            java.lang.CharSequence r0 = r15.getText()
            android.text.Spannable r0 = (android.text.Spannable) r0
            boolean r0 = androidx.core.text.util.e.b(r0, r6)
            if (r0 == 0) goto L_0x00dd
            l9.b$b r15 = l9.b.C0386b.URL
            r14.f26486g = r15
            goto L_0x00f0
        L_0x00dd:
            java.lang.CharSequence r15 = r15.getText()
            android.text.Spannable r15 = (android.text.Spannable) r15
            r0 = 2
            boolean r15 = androidx.core.text.util.e.b(r15, r0)
            if (r15 == 0) goto L_0x00ef
            l9.b$b r15 = l9.b.C0386b.EMAIL
            r14.f26486g = r15
            goto L_0x00f0
        L_0x00ef:
            r6 = r7
        L_0x00f0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.b.w(android.widget.TextView):boolean");
    }

    public void x() {
        n(this);
        if (O()) {
            R(0, this);
        }
    }

    public void y() {
    }

    public abstract void z();
}
