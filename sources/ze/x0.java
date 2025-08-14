package ze;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.n0;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.k1;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import sf.e;
import we.g0;
import we.i2;
import we.p1;

public final class x0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f40905a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private View f40906b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private RelativeLayout f40907c;

    /* renamed from: d  reason: collision with root package name */
    private int f40908d;

    /* renamed from: e  reason: collision with root package name */
    private int f40909e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40910f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f40911g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f40912h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f40913i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f40914j;

    /* renamed from: k  reason: collision with root package name */
    private JsonObject f40915k;

    /* renamed from: l  reason: collision with root package name */
    private b f40916l;

    /* renamed from: m  reason: collision with root package name */
    private final float f40917m;

    /* renamed from: n  reason: collision with root package name */
    private int f40918n;

    /* renamed from: o  reason: collision with root package name */
    private Dialog f40919o;

    /* renamed from: p  reason: collision with root package name */
    private ImageView f40920p;

    /* renamed from: q  reason: collision with root package name */
    private RelativeLayout f40921q;

    /* renamed from: r  reason: collision with root package name */
    private LinearLayout f40922r;

    /* renamed from: s  reason: collision with root package name */
    private ImageView f40923s;

    /* renamed from: t  reason: collision with root package name */
    private TextView f40924t;

    /* renamed from: u  reason: collision with root package name */
    private TextView f40925u;

    /* renamed from: v  reason: collision with root package name */
    private TextView f40926v;

    /* renamed from: w  reason: collision with root package name */
    private Button f40927w;

    /* renamed from: x  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f40928x;

    /* renamed from: y  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f40929y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f40930z;

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f40931a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final View f40932b;

        /* renamed from: c  reason: collision with root package name */
        private int f40933c = o1.tooltip_popup_layout;

        /* renamed from: d  reason: collision with root package name */
        private int f40934d = 48;

        /* renamed from: e  reason: collision with root package name */
        private int f40935e = 17;

        /* renamed from: f  reason: collision with root package name */
        private boolean f40936f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f40937g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f40938h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f40939i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f40940j;

        /* renamed from: k  reason: collision with root package name */
        private JsonObject f40941k;

        /* renamed from: l  reason: collision with root package name */
        private b f40942l;

        public a(@NotNull Context context, @NotNull View view) {
            this.f40931a = context;
            this.f40932b = view;
        }

        @NotNull
        public final x0 a() {
            return new x0(this.f40931a, this.f40932b, (RelativeLayout) LayoutInflater.from(this.f40931a).inflate(this.f40933c, (ViewGroup) null), this.f40934d, this.f40935e, this.f40936f, this.f40937g, this.f40938h, this.f40939i, this.f40940j, this.f40941k, this.f40942l, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final a b(int i10) {
            this.f40935e = i10;
            return this;
        }

        @NotNull
        public final a c() {
            this.f40938h = true;
            return this;
        }

        @NotNull
        public final a d() {
            this.f40937g = true;
            return this;
        }

        @NotNull
        public final a e() {
            this.f40939i = true;
            return this;
        }

        @NotNull
        public final a f() {
            this.f40940j = true;
            return this;
        }

        @NotNull
        public final a g(int i10) {
            this.f40934d = i10;
            return this;
        }

        @NotNull
        public final a h(@NotNull b bVar) {
            this.f40942l = bVar;
            return this;
        }

        @NotNull
        public final a i(int i10) {
            this.f40933c = i10;
            return this;
        }

        @NotNull
        public final a j() {
            this.f40936f = true;
            return this;
        }

        @NotNull
        public final a k(@NotNull JsonObject jsonObject) {
            this.f40941k = jsonObject;
            return this;
        }
    }

    public interface b {
        void a(boolean z10);

        void b();
    }

    public static final class c implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x0 f40943a;

        c(x0 x0Var) {
            this.f40943a = x0Var;
        }

        public void onViewAttachedToWindow(@NotNull View view) {
        }

        public void onViewDetachedFromWindow(@NotNull View view) {
            this.f40943a.i();
        }
    }

    private x0(Context context, View view, RelativeLayout relativeLayout, int i10, int i11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, JsonObject jsonObject, b bVar) {
        this.f40905a = context;
        this.f40906b = view;
        this.f40907c = relativeLayout;
        this.f40908d = i10;
        this.f40909e = i11;
        this.f40910f = z10;
        this.f40911g = z11;
        this.f40912h = z12;
        this.f40913i = z13;
        this.f40914j = z14;
        this.f40915k = jsonObject;
        this.f40916l = bVar;
        this.f40917m = 5.0f;
        o();
        this.f40928x = new t0(this);
        this.f40929y = new u0(this);
        this.f40930z = new c(this);
    }

    public /* synthetic */ x0(Context context, View view, RelativeLayout relativeLayout, int i10, int i11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, JsonObject jsonObject, b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, view, relativeLayout, i10, i11, z10, z11, z12, z13, z14, jsonObject, bVar);
    }

    private final float f(PointF pointF, int i10) {
        float f10;
        int r10 = w1.r(this.f40915k, "minimum_margin_x_offset", 0);
        int i11 = this.f40909e;
        if (i11 == 17) {
            f10 = pointF.x;
        } else if (i11 == 8388611) {
            return (float) e.u(r10);
        } else {
            f10 = pointF.x;
        }
        return f10 - (((float) i10) / 2.0f);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005e, code lost:
        if (r8 != 8388613) goto L_0x00bb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.graphics.PointF g() {
        /*
            r12 = this;
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>()
            android.widget.ImageView r1 = r12.f40920p
            android.graphics.RectF r1 = we.g0.a(r1)
            android.graphics.PointF r2 = new android.graphics.PointF
            float r3 = r1.centerX()
            float r4 = r1.centerY()
            r2.<init>(r3, r4)
            android.view.View r3 = r12.f40906b
            int r3 = r3.getWidth()
            int r3 = r3 / 2
            android.widget.LinearLayout r4 = r12.f40922r
            r5 = 0
            if (r4 == 0) goto L_0x002a
            int r4 = r4.getWidth()
            goto L_0x002b
        L_0x002a:
            r4 = 0
        L_0x002b:
            android.widget.LinearLayout r6 = r12.f40922r
            if (r6 == 0) goto L_0x0034
            int r6 = r6.getHeight()
            goto L_0x0035
        L_0x0034:
            r6 = 0
        L_0x0035:
            com.google.gson.JsonObject r7 = r12.f40915k
            java.lang.String r8 = "minimum_margin_y_offset"
            r9 = 0
            float r7 = com.pokerstars.mf.w1.q(r7, r8, r9)
            android.content.Context r8 = r12.f40905a
            int r7 = we.g0.e(r8, r7)
            int r8 = r12.f40918n
            r10 = 3
            r11 = 1073741824(0x40000000, float:2.0)
            if (r8 == r10) goto L_0x00ac
            r10 = 5
            if (r8 == r10) goto L_0x009e
            r10 = 48
            if (r8 == r10) goto L_0x0083
            r10 = 80
            if (r8 == r10) goto L_0x0061
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r8 == r5) goto L_0x00ac
            r4 = 8388613(0x800005, float:1.175495E-38)
            if (r8 == r4) goto L_0x009e
            goto L_0x00bb
        L_0x0061:
            float r1 = r12.f(r2, r4)
            float r1 = h(r12, r1)
            r0.x = r1
            android.widget.ImageView r1 = r12.f40920p
            if (r1 == 0) goto L_0x0080
            float r1 = r1.getY()
            float r2 = (float) r7
            float r1 = r1 - r2
            android.widget.ImageView r2 = r12.f40920p
            if (r2 == 0) goto L_0x007d
            int r5 = r2.getHeight()
        L_0x007d:
            float r2 = (float) r5
            float r9 = r1 + r2
        L_0x0080:
            r0.y = r9
            goto L_0x00bb
        L_0x0083:
            float r1 = r2.x
            float r2 = (float) r4
            float r2 = r2 / r11
            float r1 = r1 - r2
            float r1 = h(r12, r1)
            r0.x = r1
            android.widget.ImageView r1 = r12.f40920p
            if (r1 == 0) goto L_0x0099
            float r1 = r1.getY()
            float r2 = (float) r6
            float r9 = r1 - r2
        L_0x0099:
            float r1 = (float) r7
            float r9 = r9 + r1
            r0.y = r9
            goto L_0x00bb
        L_0x009e:
            float r1 = r1.right
            float r3 = (float) r3
            float r1 = r1 + r3
            r0.x = r1
            float r1 = r2.y
            float r2 = (float) r6
            float r2 = r2 / r11
            float r1 = r1 - r2
            r0.y = r1
            goto L_0x00bb
        L_0x00ac:
            float r1 = r1.left
            float r4 = (float) r4
            float r1 = r1 - r4
            float r3 = (float) r3
            float r1 = r1 - r3
            r0.x = r1
            float r1 = r2.y
            float r2 = (float) r6
            float r2 = r2 / r11
            float r1 = r1 - r2
            r0.y = r1
        L_0x00bb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.x0.g():android.graphics.PointF");
    }

    private static final float h(x0 x0Var, float f10) {
        int i10;
        float f11 = f10 - x0Var.f40917m;
        LinearLayout linearLayout = x0Var.f40922r;
        if (linearLayout != null) {
            i10 = linearLayout.getWidth();
        } else {
            i10 = 0;
        }
        int i11 = g0.n().x;
        if (f11 > ((float) (i11 - i10))) {
            return (((float) i11) - x0Var.f40917m) - ((float) i10);
        }
        if (f11 <= 0.0f) {
            return x0Var.f40917m;
        }
        return f11;
    }

    /* access modifiers changed from: private */
    public static final void l(x0 x0Var) {
        boolean z10;
        int i10;
        int i11;
        float f10;
        Number number;
        RectF b10 = g0.b(x0Var.f40906b);
        boolean z11 = true;
        float f11 = 0.0f;
        if (b10.left == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (b10.top != 0.0f) {
                z11 = false;
            }
            if (z11) {
                return;
            }
        }
        ImageView imageView = x0Var.f40920p;
        if (imageView != null) {
            i10 = imageView.getHeight();
        } else {
            i10 = 0;
        }
        ImageView imageView2 = x0Var.f40920p;
        if (imageView2 != null) {
            i11 = imageView2.getWidth();
        } else {
            i11 = 0;
        }
        int height = x0Var.f40906b.getHeight();
        if (Gravity.isVertical(x0Var.f40918n)) {
            f11 = b10.centerX() - ((float) (i11 / 2));
            Rect rect = new Rect();
            RelativeLayout relativeLayout = x0Var.f40921q;
            if (relativeLayout != null) {
                relativeLayout.getWindowVisibleDisplayFrame(rect);
            }
            if (x0Var.f40918n == 48) {
                number = Double.valueOf(((double) (rect.height() - height)) - (((double) i10) / 1.5d));
            } else {
                number = Float.valueOf(b10.bottom - ((float) g0.k()));
            }
            f10 = number.floatValue();
        } else {
            f10 = 0.0f;
        }
        int r10 = w1.r(x0Var.f40915k, "minimum_margin_arrow_x_offset", 0);
        ImageView imageView3 = x0Var.f40920p;
        if (imageView3 != null) {
            if (r10 != 0) {
                f11 = (float) e.u(r10);
            }
            imageView3.setX(f11);
        }
        ImageView imageView4 = x0Var.f40920p;
        if (imageView4 != null) {
            imageView4.setY(f10);
        }
    }

    /* access modifiers changed from: private */
    public static final void m(x0 x0Var) {
        PointF g10 = x0Var.g();
        LinearLayout linearLayout = x0Var.f40922r;
        if (linearLayout != null) {
            linearLayout.setX(g10.x);
        }
        LinearLayout linearLayout2 = x0Var.f40922r;
        if (linearLayout2 != null) {
            linearLayout2.setY(g10.y);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        if (r0 != 8388613) goto L_0x005b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n() {
        /*
            r4 = this;
            android.widget.ImageView r0 = new android.widget.ImageView
            android.content.Context r1 = r4.f40905a
            r0.<init>(r1)
            r4.f40920p = r0
            com.google.gson.JsonObject r0 = r4.f40915k
            java.lang.String r1 = "arrow-drawable"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r1)
            if (r0 == 0) goto L_0x0080
            android.widget.ImageView r1 = r4.f40920p
            if (r1 == 0) goto L_0x0024
            android.content.Context r2 = r4.f40905a
            int r0 = we.o0.m(r0)
            android.graphics.drawable.Drawable r0 = androidx.core.content.a.getDrawable(r2, r0)
            r1.setImageDrawable(r0)
        L_0x0024:
            int r0 = r4.f40918n
            r1 = 3
            if (r0 == r1) goto L_0x0051
            r1 = 5
            if (r0 == r1) goto L_0x0046
            r1 = 80
            if (r0 == r1) goto L_0x003b
            r1 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 == r1) goto L_0x0051
            r1 = 8388613(0x800005, float:1.175495E-38)
            if (r0 == r1) goto L_0x0046
            goto L_0x005b
        L_0x003b:
            android.widget.ImageView r0 = r4.f40920p
            if (r0 != 0) goto L_0x0040
            goto L_0x005b
        L_0x0040:
            r1 = 1127481344(0x43340000, float:180.0)
            r0.setRotation(r1)
            goto L_0x005b
        L_0x0046:
            android.widget.ImageView r0 = r4.f40920p
            if (r0 != 0) goto L_0x004b
            goto L_0x005b
        L_0x004b:
            r1 = 1119092736(0x42b40000, float:90.0)
            r0.setRotation(r1)
            goto L_0x005b
        L_0x0051:
            android.widget.ImageView r0 = r4.f40920p
            if (r0 != 0) goto L_0x0056
            goto L_0x005b
        L_0x0056:
            r1 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r0.setRotation(r1)
        L_0x005b:
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            android.content.Context r1 = r4.f40905a
            r2 = 1107296256(0x42000000, float:32.0)
            int r1 = we.g0.e(r1, r2)
            android.content.Context r3 = r4.f40905a
            int r2 = we.g0.e(r3, r2)
            r3 = 0
            r0.<init>(r1, r2, r3)
            android.widget.ImageView r1 = r4.f40920p
            if (r1 != 0) goto L_0x0074
            goto L_0x0077
        L_0x0074:
            r1.setLayoutParams(r0)
        L_0x0077:
            android.widget.RelativeLayout r0 = r4.f40921q
            if (r0 == 0) goto L_0x0080
            android.widget.ImageView r1 = r4.f40920p
            r0.addView(r1)
        L_0x0080:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.x0.n():void");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void o() {
        int i10;
        Window window;
        Window window2;
        this.f40918n = Gravity.getAbsoluteGravity(this.f40908d, n0.F(this.f40906b));
        if (this.f40910f) {
            i10 = 16973840;
        } else {
            i10 = 16973841;
        }
        Dialog dialog = new Dialog(this.f40905a, i10);
        this.f40919o = dialog;
        dialog.requestWindowFeature(1);
        Dialog dialog2 = this.f40919o;
        if (dialog2 != null) {
            dialog2.setContentView(this.f40907c);
        }
        Dialog dialog3 = this.f40919o;
        int i11 = 0;
        if (dialog3 != null) {
            dialog3.setCancelable(false);
        }
        Dialog dialog4 = this.f40919o;
        WindowManager.LayoutParams layoutParams = null;
        if (dialog4 != null) {
            window = dialog4.getWindow();
        } else {
            window = null;
        }
        if (window != null) {
            layoutParams = window.getAttributes();
        }
        if (layoutParams != null) {
            layoutParams.gravity = 17;
        }
        if (window != null) {
            window.setAttributes(layoutParams);
        }
        Dialog dialog5 = this.f40919o;
        if (!(dialog5 == null || (window2 = dialog5.getWindow()) == null)) {
            window2.setLayout(-1, -1);
        }
        this.f40921q = (RelativeLayout) this.f40907c.findViewById(m1.tooltip_content_view);
        this.f40922r = (LinearLayout) this.f40907c.findViewById(m1.content_holder);
        this.f40923s = (ImageView) this.f40907c.findViewById(m1.popup_image);
        this.f40924t = (TextView) this.f40907c.findViewById(m1.popup_title);
        this.f40925u = (TextView) this.f40907c.findViewById(m1.popup_text);
        this.f40926v = (TextView) this.f40907c.findViewById(m1.popup_footer);
        Button button = (Button) this.f40907c.findViewById(m1.popup_close_button);
        this.f40927w = button;
        if (button != null) {
            if (!this.f40911g) {
                i11 = 8;
            }
            button.setVisibility(i11);
        }
        RelativeLayout relativeLayout = this.f40921q;
        if (relativeLayout != null) {
            relativeLayout.setOnTouchListener(new v0(this));
        }
        n();
        q();
    }

    /* access modifiers changed from: private */
    public static final boolean p(x0 x0Var, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (x0Var.f40913i && g0.a(x0Var.f40906b).contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                b bVar = x0Var.f40916l;
                if (bVar != null) {
                    bVar.a(true);
                }
                x0Var.i();
                return true;
            } else if (x0Var.f40914j) {
                b bVar2 = x0Var.f40916l;
                if (bVar2 != null) {
                    bVar2.a(false);
                }
                x0Var.i();
            }
        }
        return true;
    }

    private final void q() {
        ViewGroup.LayoutParams layoutParams;
        int i10;
        int i11;
        LinearLayout linearLayout;
        JsonObject jsonObject = this.f40915k;
        if (jsonObject != null) {
            d.K(this.f40921q, jsonObject);
            if (w1.z(jsonObject, "content_holder.bgnd") == null && (linearLayout = this.f40922r) != null) {
                linearLayout.setBackground(androidx.core.content.a.getDrawable(this.f40905a, k1.rounded_rectangle_with_shadow));
            }
            String A = w1.A(jsonObject, "popup_title", "text");
            if (A == null) {
                A = "";
            }
            String r10 = z2.r(A, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            TextView textView = this.f40924t;
            if (textView != null) {
                textView.setText(p1.n(r10).toString());
            }
            LinearLayout linearLayout2 = this.f40922r;
            if (linearLayout2 != null) {
                layoutParams = linearLayout2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                if (g0.z() && (i10 = layoutParams2.height) > 0 && (i11 = layoutParams2.width) > 0) {
                    layoutParams2.width = i10;
                    layoutParams2.height = i11;
                }
                LinearLayout linearLayout3 = this.f40922r;
                if (linearLayout3 != null) {
                    linearLayout3.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s(x0 x0Var) {
        if (x0Var.f40906b.isShown()) {
            Button button = x0Var.f40927w;
            if (button != null) {
                button.setOnClickListener(new w0(x0Var));
            }
            b bVar = x0Var.f40916l;
            if (bVar != null) {
                bVar.b();
            }
            Dialog dialog = x0Var.f40919o;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void t(x0 x0Var, View view) {
        b bVar = x0Var.f40916l;
        if (bVar != null) {
            bVar.a(false);
        }
        x0Var.i();
    }

    public final void i() {
        i2.p(this.f40922r, this.f40929y);
        i2.p(this.f40922r, this.f40928x);
        this.f40928x = null;
        this.f40929y = null;
        this.f40916l = null;
        Dialog dialog = this.f40919o;
        if (dialog != null) {
            e.j(dialog);
        }
    }

    public final View j(int i10) {
        View findViewById = this.f40907c.findViewById(i10);
        if (findViewById instanceof View) {
            return findViewById;
        }
        return null;
    }

    public final boolean k() {
        Dialog dialog = this.f40919o;
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    public final void r() {
        if (!k()) {
            i2.o(this.f40921q, this.f40929y);
            i2.o(this.f40922r, this.f40928x);
            if (this.f40912h) {
                this.f40906b.addOnAttachStateChangeListener(this.f40930z);
            }
            this.f40906b.post(new s0(this));
        }
    }
}
