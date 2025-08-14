package l8;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.ExoPlayer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.u3;
import gb.z3;
import l9.c;
import n8.d;
import sa.n0;
import y7.o;
import y7.p;
import y7.q;
import y7.r;
import y7.s;
import y7.t;
import y7.u;
import y7.y;

public class i0 extends c {

    /* renamed from: w  reason: collision with root package name */
    protected static int f18624w;

    /* renamed from: x  reason: collision with root package name */
    protected static String[] f18625x;

    /* renamed from: y  reason: collision with root package name */
    protected static String[] f18626y;

    /* renamed from: o  reason: collision with root package name */
    protected TextView f18627o;

    /* renamed from: p  reason: collision with root package name */
    protected ImageView f18628p;

    /* renamed from: q  reason: collision with root package name */
    protected ImageView f18629q;

    /* renamed from: r  reason: collision with root package name */
    protected b f18630r;

    /* renamed from: s  reason: collision with root package name */
    protected z3.c f18631s;

    /* renamed from: t  reason: collision with root package name */
    protected k8.a f18632t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f18633u;

    /* renamed from: v  reason: collision with root package name */
    private String f18634v;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18635a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f18636b;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|(2:17|18)|19|21|22|23|24|25|26|28) */
        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|21|22|23|24|25|26|28) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0065 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x006f */
        static {
            /*
                gb.z3$b[] r0 = gb.z3.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18636b = r0
                r1 = 1
                gb.z3$b r2 = gb.z3.b.SENT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f18636b     // Catch:{ NoSuchFieldError -> 0x001d }
                gb.z3$b r3 = gb.z3.b.RECEIVED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f18636b     // Catch:{ NoSuchFieldError -> 0x0028 }
                gb.z3$b r4 = gb.z3.b.READ     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r3 = f18636b     // Catch:{ NoSuchFieldError -> 0x0033 }
                gb.z3$b r4 = gb.z3.b.ERROR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r3 = f18636b     // Catch:{ NoSuchFieldError -> 0x003e }
                gb.z3$b r4 = gb.z3.b.QUEUED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5 = 5
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r3 = f18636b     // Catch:{ NoSuchFieldError -> 0x0049 }
                gb.z3$b r4 = gb.z3.b.PENDING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r5 = 6
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r3 = f18636b     // Catch:{ NoSuchFieldError -> 0x0054 }
                gb.z3$b r4 = gb.z3.b.OFFLINE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r5 = 7
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                l8.i0$b[] r3 = l8.i0.b.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f18635a = r3
                l8.i0$b r4 = l8.i0.b.NONE     // Catch:{ NoSuchFieldError -> 0x0065 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0065 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0065 }
            L_0x0065:
                int[] r1 = f18635a     // Catch:{ NoSuchFieldError -> 0x006f }
                l8.i0$b r3 = l8.i0.b.TEXT     // Catch:{ NoSuchFieldError -> 0x006f }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                int[] r0 = f18635a     // Catch:{ NoSuchFieldError -> 0x0079 }
                l8.i0$b r1 = l8.i0.b.ICON     // Catch:{ NoSuchFieldError -> 0x0079 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0079 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0079 }
            L_0x0079:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l8.i0.a.<clinit>():void");
        }
    }

    private enum b {
        ICON,
        TEXT,
        NONE
    }

    public i0(View view, z3.c cVar) {
        super(view);
        this.f18631s = cVar;
        this.f18627o = (TextView) view.findViewById(t.lpui_message_state_text);
        this.f18628p = (ImageView) view.findViewById(t.lpui_message_state_icon);
        this.f18629q = (ImageView) view.findViewById(t.lpui_message_error);
        f18624w = m7.b.g(u.message_receive_icons);
        if (u()) {
            this.f18630r = b.NONE;
        } else if (f18624w == 0) {
            this.f18630r = b.TEXT;
        } else {
            this.f18630r = b.ICON;
        }
        Resources resources = this.f18627o.getContext().getApplicationContext().getResources();
        f18625x = resources.getStringArray(o.message_receive_text);
        f18626y = resources.getStringArray(o.lp_message_status_accessibility_text);
        o0();
    }

    private String a0(z3.b bVar) {
        try {
            switch (a.f18636b[bVar.ordinal()]) {
                case 1:
                    return f18626y[0];
                case 2:
                    return f18626y[1];
                case 3:
                    return f18626y[2];
                case 4:
                    return f18626y[3];
                case 5:
                case 6:
                case 7:
                    return f18626y[4];
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        return "";
    }

    private int b0(z3.b bVar) {
        int i10 = a.f18636b[bVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                int i11 = f18624w;
                if (i11 >= 2) {
                    return s.lpmessaging_ui_ic_msg_received;
                }
                if (i11 == 1) {
                    return s.lpmessaging_ui_ic_msg_sent;
                }
                return 17170445;
            } else if (i10 == 3) {
                int i12 = f18624w;
                if (i12 >= 3) {
                    return s.lpmessaging_ui_ic_msg_read;
                }
                if (i12 == 2) {
                    return s.lpmessaging_ui_ic_msg_received;
                }
                if (i12 == 1) {
                    return s.lpmessaging_ui_ic_msg_sent;
                }
                return 17170445;
            } else if ((i10 == 5 || i10 == 6 || i10 == 7) && f18624w >= 1) {
                return s.lpmessaging_ui_ic_state_sending;
            } else {
                return 17170445;
            }
        } else if (f18624w >= 1) {
            return s.lpmessaging_ui_ic_msg_sent;
        } else {
            return 17170445;
        }
    }

    private String c0(z3.b bVar) {
        switch (a.f18636b[bVar.ordinal()]) {
            case 1:
                return f18625x[0];
            case 2:
                return f18625x[1];
            case 3:
                return f18625x[2];
            case 4:
                return f18625x[3];
            case 5:
            case 6:
            case 7:
                return f18625x[4];
            default:
                return "";
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(View view) {
        k0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean f0(View view) {
        o();
        return j0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0() {
        p0(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(d dVar, z3.c cVar, View view) {
        int l02 = l0(dVar, cVar);
        if (l02 != -1) {
            Toast.makeText(this.f18629q.getContext(), l02, 0).show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0() {
        ImageView imageView = this.f18629q;
        if (imageView != null) {
            imageView.sendAccessibilityEvent(64);
            imageView.performAccessibilityAction(64, (Bundle) null);
        }
    }

    private void o0() {
        if (this.f26483d != null) {
            G(new d0(this));
            H(new e0(this));
        }
    }

    private void p0(int i10) {
        int i11 = a.f18635a[this.f18630r.ordinal()];
        if (i11 == 1) {
            this.f18627o.setVisibility(8);
        } else if (i11 == 2) {
            this.f18627o.setVisibility(i10);
        } else if (i11 == 3) {
            this.f18628p.setVisibility(i10);
        }
    }

    public void Q() {
        String str;
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_you);
            String d02 = d0();
            String str2 = context.getResources().getString(y.lp_accessibility_resend) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + context.getResources().getString(y.lp_accessibility_chat_message);
            if (this.f18633u) {
                str = context.getResources().getString(y.lp_accessibility_link);
                this.f26483d.setContentDescription(q() + ", " + str + ",  " + this.f26477n);
            } else {
                str = "";
            }
            this.f18629q.setContentDescription(str2);
            C(string + ": " + this.f26483d.getText().toString() + ", " + str + ", " + this.f26477n + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + d02);
        }
    }

    public void Y() {
        m9.a.c(this.f26483d, q.consumer_bubble_stroke_color, r.consumer_bubble_stroke_width);
        m9.a.b(this.f26483d, q.consumer_bubble_background_color);
        m9.a.d(this.f26483d, q.consumer_bubble_message_text_color);
        m9.a.e(this.f26483d, q.consumer_bubble_message_link_text_color);
        m9.a.d(this.f26484e, q.consumer_bubble_timestamp_text_color);
        m9.a.d(this.f18627o, q.consumer_bubble_state_text_color);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String Z() {
        String str = this.f18634v;
        return str == null ? "" : str;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String d0() {
        return u() ? "" : Z();
    }

    public boolean j0() {
        k8.a aVar = this.f18632t;
        if (aVar == null) {
            return false;
        }
        return E(aVar.f(s(), this, (u3) null));
    }

    /* access modifiers changed from: protected */
    public void k0() {
        k8.a aVar = this.f18632t;
        if (aVar != null && aVar.h()) {
            D(aVar.e(s(), this, (u3) null));
        }
    }

    /* access modifiers changed from: protected */
    public int l0(d dVar, z3.c cVar) {
        return n0.b().a().G0(dVar.c(), dVar.b(), cVar, false);
    }

    public void m(Bundle bundle, d dVar) {
        super.m(bundle, dVar);
        int i10 = bundle.getInt("EXTRA_MESSAGE_STATE", -1);
        if (i10 > -1) {
            q0(z3.b.values()[i10], z3.c.values()[this.f18631s.ordinal()], dVar);
        }
        Q();
    }

    public void m0(k8.a aVar) {
        this.f18632t = aVar;
    }

    public void n0(String str, boolean z10) {
        float f10;
        int i10;
        this.f26483d.setAutoLinkMask(0);
        this.f26483d.setLinksClickable(z10);
        if (z10) {
            this.f26483d.setMovementMethod(new j8.a(this.f18632t));
            I(str);
            B();
            if (w(this.f26483d)) {
                androidx.core.view.n0.l(this.f26483d);
                this.f18633u = true;
                i10 = 1;
            } else {
                this.f18633u = false;
                i10 = 2;
            }
            this.f26483d.setImportantForAccessibility(i10);
        } else {
            this.f26483d.setText(str);
        }
        if (m7.b.b(p.is_enable_enlarge_emojis)) {
            int c10 = p9.c.c(str);
            if (c10 == 1) {
                f10 = this.f26483d.getContext().getResources().getDimension(r.xxxxlarge_text_size);
            } else if (c10 != 2) {
                f10 = this.f26483d.getContext().getResources().getDimension(r.f18959g);
            } else {
                f10 = this.f26483d.getContext().getResources().getDimension(r.xxxlarge_text_size);
            }
            this.f26483d.setTextSize(0, (float) ((int) f10));
        }
    }

    public void q0(z3.b bVar, z3.c cVar, d dVar) {
        if (bVar == z3.b.QUEUED || bVar == z3.b.PENDING) {
            p0(8);
            this.f18627o.postDelayed(new f0(this), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        } else {
            p0(0);
        }
        this.f18634v = a0(bVar);
        int i10 = a.f18635a[this.f18630r.ordinal()];
        if (i10 == 1) {
            this.f18627o.setVisibility(8);
            this.f18628p.setVisibility(8);
        } else if (i10 == 2) {
            this.f18627o.setText(c0(bVar));
        } else if (i10 == 3) {
            this.f18628p.setImageResource(b0(bVar));
            this.f18627o.setText(c0(bVar));
        }
        if (bVar == z3.b.ERROR) {
            this.f18629q.setVisibility(0);
            this.f18629q.setOnClickListener(new g0(this, dVar, cVar));
            this.f18629q.postDelayed(new h0(this), 50);
        } else {
            this.f18629q.setVisibility(8);
        }
        Q();
    }

    public void y() {
        super.y();
        Y();
    }
}
