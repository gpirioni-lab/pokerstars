package o9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Build;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import k9.e;
import k9.h;
import k9.i;
import s9.l0;
import s9.m;
import s9.r;
import s9.r0;
import s9.x;

public abstract class f extends LinearLayout implements m {
    /* access modifiers changed from: private */
    public d A = d.NONE;
    private x B = new c();

    /* renamed from: a  reason: collision with root package name */
    protected EditText f27500a;

    /* renamed from: b  reason: collision with root package name */
    protected Button f27501b;

    /* renamed from: c  reason: collision with root package name */
    protected ImageButton f27502c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ImageSwitcher f27503d;

    /* renamed from: e  reason: collision with root package name */
    protected ImageButton f27504e;

    /* renamed from: f  reason: collision with root package name */
    protected ViewSwitcher f27505f;

    /* renamed from: g  reason: collision with root package name */
    protected n f27506g;

    /* renamed from: h  reason: collision with root package name */
    protected o f27507h;

    /* renamed from: i  reason: collision with root package name */
    private Animation f27508i;

    /* renamed from: j  reason: collision with root package name */
    private Animation f27509j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f27510k;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f27511l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f27512m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f27513n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public p f27514o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public ViewGroup f27515p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public String f27516q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public String f27517r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public String f27518s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public String f27519t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public String f27520u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public String f27521v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public Bitmap f27522w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public boolean f27523x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public boolean f27524y;

    /* renamed from: z  reason: collision with root package name */
    protected boolean f27525z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            f.this.O(editable.toString());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            f.this.Q();
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            boolean z10;
            if (f.this.f27500a.getTag() == "TEXT_SOURCE_SPEECH_RECOGNITION") {
                z10 = true;
            } else {
                z10 = false;
            }
            if (f.this.I() && !z10) {
                f.this.f0();
            }
            String trim = f.this.f27500a.getText().toString().trim();
            String unused = f.this.f27521v = trim;
            if (!TextUtils.isEmpty(trim)) {
                if (f.this.f27523x) {
                    f.this.E(trim);
                }
                d q10 = f.this.A;
                d dVar = d.HAS_TEXT;
                if (q10 != dVar) {
                    d unused2 = f.this.A = dVar;
                    f.this.R(true);
                    f.this.h0();
                    return;
                }
                return;
            }
            String unused3 = f.this.f27519t = "";
            f.this.z();
            if (f.this.A == d.HAS_TEXT) {
                d unused4 = f.this.A = d.NONE;
                f.this.R(false);
                f.this.h0();
            }
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private l f27527a = new a();

        class a implements l {
            a() {
            }

            public void a() {
                Drawable b10 = d0.a.b(f.this.getContext(), e.lpinfra_ui_ic_attach);
                b10.setColorFilter(f.this.getResources().getColor(k9.c.lp_file_attach_icon_clip_color), PorterDuff.Mode.MULTIPLY);
                f.this.f27503d.setImageDrawable(b10);
                f.this.f27503d.setContentDescription(f.this.getResources().getString(i.lp_accessibility_attachment_menu_button_collapsed));
                f.this.requestFocus();
            }
        }

        b() {
        }

        public void onClick(View view) {
            if (f.this.f27514o == null) {
                return;
            }
            if (f.this.f27514o.a()) {
                f.this.f27514o.hide();
                return;
            }
            if (f.this.f27515p != null) {
                f.this.f27515p.setVisibility(8);
            }
            Drawable b10 = d0.a.b(f.this.getContext(), e.lpinfra_ui_ic_close);
            b10.setColorFilter(f.this.getResources().getColor(k9.c.lp_file_close_icon_clip_color), PorterDuff.Mode.MULTIPLY);
            f.this.f27503d.setImageDrawable(b10);
            f.this.f27503d.setContentDescription(f.this.getResources().getString(i.lp_accessibility_attachment_menu_button_expanded));
            f.this.f27514o.show();
            f.this.f27514o.setOnCloseListener(this.f27527a);
        }
    }

    class c implements x {
        c() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(View view) {
            b();
            f.this.f27515p.setVisibility(8);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void j(ImageView imageView) {
            imageView.setVisibility(8);
            imageView.setImageDrawable((Drawable) null);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k(ImageView imageView) {
            imageView.setImageBitmap(f.this.f27522w);
            imageView.setVisibility(0);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void l(ImageView imageView) {
            imageView.setVisibility(8);
            imageView.setImageDrawable((Drawable) null);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void m(l0 l0Var, ImageView imageView) {
            if (l0Var.d().isEmpty()) {
                imageView.post(new i(imageView));
                return;
            }
            f fVar = f.this;
            Bitmap unused = fVar.f27522w = r.e(fVar.getContext(), l0Var.d(), imageView.getWidth(), imageView.getHeight());
            if (f.this.f27522w != null) {
                imageView.post(new j(this, imageView));
            } else {
                imageView.post(new k(imageView));
            }
        }

        private boolean n(l0 l0Var) {
            int i10;
            int i11;
            int i12;
            int i13;
            boolean z10 = true;
            if (l0Var.e().isEmpty()) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            if (l0Var.a().isEmpty()) {
                i11 = i10 - 1;
            } else {
                i11 = i10 + 1;
            }
            if (l0Var.f().isEmpty()) {
                i12 = i11 - 1;
            } else {
                i12 = i11 + 1;
            }
            if (l0Var.d().isEmpty()) {
                i13 = i12 - 1;
            } else {
                i13 = i12 + 1;
            }
            f fVar = f.this;
            if (i13 < 0) {
                z10 = false;
            }
            return fVar.f27524y = z10;
        }

        public void a() {
        }

        public void b() {
            ImageView imageView = (ImageView) ((LayoutInflater) f.this.getContext().getSystemService("layout_inflater")).inflate(h.lpinfra_ui_enter_message_preview_content_layout, (ViewGroup) null).findViewById(k9.f.image_post_set);
            imageView.setImageDrawable((Drawable) null);
            imageView.setVisibility(8);
        }

        public void c(l0 l0Var, boolean z10) {
            if (z10 || l0Var == null || TextUtils.isEmpty(l0Var.b())) {
                f.this.f27515p.setVisibility(8);
                f.this.z();
                String unused = f.this.f27519t = "";
            } else if (!f.this.f27500a.getText().toString().trim().isEmpty() && f.this.f27521v.equals(f.this.f27500a.getText().toString().trim()) && l0Var.b().equalsIgnoreCase(r0.o(f.this.f27521v))) {
                if (n(l0Var) && f.this.f27523x) {
                    ImageView imageView = (ImageView) f.this.f27515p.findViewById(k9.f.image_post_set);
                    TextView textView = (TextView) f.this.f27515p.findViewById(k9.f.f26336y);
                    TextView textView2 = (TextView) f.this.f27515p.findViewById(k9.f.f26331b);
                    imageView.setImageDrawable((Drawable) null);
                    f.this.f27515p.setVisibility(0);
                    ((ImageButton) f.this.f27515p.findViewById(k9.f.close_btn)).setOnClickListener(new g(this));
                    l0Var.m(p9.b.a(l0Var.b(), l0Var.d()));
                    AsyncTask.execute(new h(this, l0Var, imageView));
                    if (Build.VERSION.SDK_INT >= 24) {
                        textView.setText(Html.fromHtml(l0Var.f(), 63));
                        textView2.setText(Html.fromHtml(l0Var.a(), 63));
                    } else {
                        textView.setText(Html.fromHtml(l0Var.f()));
                        textView2.setText(Html.fromHtml(l0Var.a()));
                    }
                }
                String unused2 = f.this.f27516q = l0Var.f();
                String unused3 = f.this.f27517r = l0Var.a();
                String unused4 = f.this.f27519t = l0Var.g();
                String unused5 = f.this.f27518s = l0Var.d();
                String unused6 = f.this.f27520u = l0Var.e();
            }
        }
    }

    private enum d {
        HAS_TEXT,
        NONE
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        G(context);
    }

    private void B() {
        this.f27503d.setEnabled(false);
        this.f27503d.setAlpha(0.5f);
    }

    private void C() {
        this.f27503d.setEnabled(true);
        this.f27503d.setAlpha(1.0f);
    }

    public static String[] D(String str) {
        ArrayList arrayList = new ArrayList();
        String[] split = str.split("\\s+");
        for (int i10 = 0; i10 < split.length; i10++) {
            if (t9.a.f28333h.matcher(split[i10]).matches()) {
                arrayList.add(split[i10]);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* access modifiers changed from: private */
    public void E(String str) {
        String[] D = D(str);
        if (D.length > 0) {
            new r0().j(this.B, D[0]);
        } else {
            z();
        }
    }

    private void G(Context context) {
        LayoutInflater.from(context).inflate(h.lpinfra_ui_enter_message_layout, this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ View J() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return imageView;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean K(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        V();
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void L() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(View view) {
        V();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(View view) {
        V();
    }

    private void Y() {
        this.f27503d.setInAnimation(this.f27509j);
        this.f27503d.setOutAnimation(this.f27508i);
    }

    private void Z() {
        this.f27512m = w7.b.e().d("kill_switch_photo_sharing_enabled_preference_key", "appLevelPreferences", true);
        this.f27513n = w7.b.e().d("site_settings_photo_sharing_enabled_preference_key", "appLevelPreferences", true);
        if (!m7.b.b(k9.b.enable_photo_sharing) || !this.f27512m || !this.f27513n) {
            this.f27503d.setVisibility(8);
        }
        this.f27508i = AnimationUtils.loadAnimation(getContext(), k9.a.menu_icon_amination_out);
        this.f27509j = AnimationUtils.loadAnimation(getContext(), k9.a.menu_icon_amination_in);
        this.f27503d.setFactory(new c(this));
        Drawable b10 = d0.a.b(getContext(), e.lpinfra_ui_ic_attach);
        b10.setColorFilter(getResources().getColor(k9.c.lp_file_attach_icon_clip_color), PorterDuff.Mode.MULTIPLY);
        this.f27503d.setImageDrawable(b10);
        B();
        this.f27503d.setOnClickListener(new b());
    }

    private void a0() {
        this.f27500a.setHint(i.f26337h);
        if (m7.b.b(k9.b.f26326a)) {
            this.f27500a.setInputType(278529);
            this.f27500a.setImeOptions(4);
            this.f27500a.setOnEditorActionListener(new e(this));
        } else {
            this.f27500a.setInputType(147457);
        }
        this.f27500a.setTextSize(2, 14.0f);
        this.f27500a.setTextColor(androidx.core.content.a.getColor(getContext(), k9.c.f26330b));
        this.f27500a.setHintTextColor(androidx.core.content.a.getColor(getContext(), k9.c.f26329a));
        this.f27500a.setLinksClickable(false);
        this.f27500a.cancelLongPress();
        this.f27500a.addTextChangedListener(new a());
    }

    private void b0() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.f27501b.setMaxWidth(displayMetrics.widthPixels / 2);
    }

    private void c0() {
        if (m7.b.b(k9.b.f26328g)) {
            this.f27502c.setVisibility(0);
            this.f27501b.setVisibility(8);
            this.f27502c.setOnClickListener(new a(this));
        } else {
            this.f27502c.setVisibility(8);
            this.f27501b.setVisibility(0);
            this.f27501b.setOnClickListener(new b(this));
        }
        b0();
    }

    private void g0() {
        if (this.f27510k || this.f27525z) {
            y();
            C();
            Y();
            return;
        }
        if (this.f27514o.a()) {
            this.f27514o.hide();
        }
        y();
        B();
    }

    private void y() {
        this.f27503d.setInAnimation((Animation) null);
        this.f27503d.setOutAnimation((Animation) null);
    }

    /* access modifiers changed from: private */
    public void z() {
        this.f27518s = "";
        this.f27519t = "";
        this.f27517r = "";
        this.f27516q = "";
        this.f27522w = null;
        x xVar = this.B;
        if (xVar != null) {
            xVar.b();
        }
        ViewGroup viewGroup = this.f27515p;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public void A() {
        this.f27500a.setText("");
        z();
    }

    /* access modifiers changed from: protected */
    public void F(@Nullable View view) {
        InputMethodManager inputMethodManager;
        if (view != null && view.getContext() != null && (inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* access modifiers changed from: protected */
    public boolean H() {
        return !TextUtils.isEmpty(this.f27500a.getText().toString().trim());
    }

    /* access modifiers changed from: protected */
    public abstract boolean I();

    /* access modifiers changed from: protected */
    public abstract void O(String str);

    public void P() {
        String text = getText();
        String b10 = this.f27506g.b();
        m a10 = n7.f.f17122g.a();
        w7.b.e().n("KEY_TYPED_TEXT", b10, n7.e.b(a10, text));
        w7.b.e().l("KEY_TYPED_TEXT_ENCRYPT_VERSION", b10, a10.ordinal());
    }

    /* access modifiers changed from: protected */
    public abstract void Q();

    /* access modifiers changed from: protected */
    public abstract void R(boolean z10);

    public void S(boolean z10) {
        this.f27511l = z10;
        h0();
    }

    /* access modifiers changed from: protected */
    public void T() {
        this.f27500a.requestFocus();
        EditText editText = this.f27500a;
        editText.setSelection(editText.length());
    }

    public void U() {
        EditText editText;
        String b10 = this.f27506g.b();
        String i10 = w7.b.e().i("KEY_TYPED_TEXT", b10, "");
        if (w7.b.e().c("KEY_TYPED_TEXT_ENCRYPT_VERSION", b10)) {
            String a10 = n7.e.a(m.fromInt(w7.b.e().f("KEY_TYPED_TEXT_ENCRYPT_VERSION", b10, 1)), i10);
            if (!TextUtils.isEmpty(a10) && (editText = this.f27500a) != null) {
                editText.setText(a10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void V() {
        String trim = this.f27500a.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            if (TextUtils.isEmpty(this.f27519t) || !this.f27524y) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("BaseEnterMessage", "url send Message, mIsSufficientToDisplayLinkPreview: " + this.f27524y);
                W(trim);
            } else {
                u7.c.f17176a.a("BaseEnterMessage", "url sendMessageWithURL");
                X(trim, this.f27519t, this.f27516q, this.f27518s, this.f27517r, this.f27520u);
            }
            z();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void W(String str);

    /* access modifiers changed from: protected */
    public abstract void X(String str, String str2, String str3, String str4, String str5, String str6);

    /* access modifiers changed from: protected */
    public abstract boolean d0();

    /* access modifiers changed from: protected */
    public void e0() {
        if (com.liveperson.infra.e.b().d()) {
            Toast.makeText(getContext(), i.f26338m, 1).show();
        }
    }

    public void f(boolean z10) {
        this.f27510k = z10;
        g0();
        this.f27512m = w7.b.e().d("kill_switch_photo_sharing_enabled_preference_key", "appLevelPreferences", true);
        this.f27513n = w7.b.e().d("site_settings_photo_sharing_enabled_preference_key", "appLevelPreferences", true);
        if (!m7.b.b(k9.b.enable_photo_sharing) || !this.f27512m || !this.f27513n) {
            this.f27503d.setVisibility(8);
        } else {
            this.f27503d.setVisibility(0);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void f0();

    public String getText() {
        EditText editText = this.f27500a;
        return editText != null ? editText.getText().toString() : "";
    }

    /* access modifiers changed from: protected */
    public void h0() {
        if (d0()) {
            if (H() && ((this.f27510k && this.f27511l) || this.f27525z)) {
                this.f27501b.setEnabled(true);
                this.f27502c.setEnabled(true);
            } else if (!H()) {
                this.f27501b.setEnabled(false);
                this.f27502c.setEnabled(false);
                z();
            } else {
                this.f27501b.setEnabled(false);
                this.f27502c.setEnabled(false);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f27500a = (EditText) findViewById(k9.f.f26335i);
        this.f27501b = (Button) findViewById(k9.f.f26333g);
        this.f27502c = (ImageButton) findViewById(k9.f.f26334h);
        this.f27503d = (ImageSwitcher) findViewById(k9.f.f26332d);
        this.f27504e = (ImageButton) findViewById(k9.f.lpui_voice_trash_button);
        this.f27505f = (ViewSwitcher) findViewById(k9.f.lpui_enter_view_switcher);
        this.f27523x = m7.b.b(k9.b.link_preview_enable_real_time_preview);
        this.f27515p = (ViewGroup) findViewById(k9.f.lpui_drop_preview_view);
        a0();
        c0();
        Z();
    }

    public void setBrandIdProvider(n nVar) {
        this.f27506g = nVar;
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f27500a.setEnabled(z10);
        this.f27503d.setEnabled(z10);
        if (z10) {
            g0();
            return;
        }
        this.f27501b.setEnabled(false);
        this.f27502c.setEnabled(false);
    }

    public void setEnterMessageListener(o oVar) {
        this.f27507h = oVar;
    }

    public void setIsOfflineMessagingEnabled(boolean z10) {
        this.f27525z = z10;
        if (z10) {
            g0();
        }
    }

    public void setOverflowMenu(p pVar) {
        this.f27514o = pVar;
        pVar.setOnCloseListener(new d());
    }
}
