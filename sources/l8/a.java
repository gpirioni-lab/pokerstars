package l8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.j;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.z3;
import java.io.File;
import p7.e;
import rb.d;
import s9.i0;
import u7.c;
import ua.g;
import y7.s;
import y7.t;
import y7.y;

public class a extends p {

    /* renamed from: s  reason: collision with root package name */
    public ImageView f18577s;

    /* renamed from: t  reason: collision with root package name */
    protected ImageView f18578t;

    /* renamed from: u  reason: collision with root package name */
    protected p0 f18579u;

    /* renamed from: v  reason: collision with root package name */
    protected z3.c f18580v;

    /* renamed from: w  reason: collision with root package name */
    private int f18581w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f18582x;

    /* renamed from: l8.a$a  reason: collision with other inner class name */
    class C0262a extends p0 {
        C0262a(View view, z3.c cVar) {
            super(view, cVar);
        }

        /* access modifiers changed from: protected */
        public void f() {
            a.this.f18579u.l();
            a.this.f18579u.f18672a.setVisibility(4);
        }

        /* access modifiers changed from: protected */
        public void g() {
            a.this.f18579u.l();
            a.this.f18579u.f18672a.setVisibility(0);
            a.this.f18579u.f18672a.setImageResource(s.lpmessaging_ui_image_download);
        }

        /* access modifiers changed from: protected */
        public void h() {
            a.this.f18579u.f18672a.setVisibility(0);
            a.this.f18579u.k();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18584a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                ua.g[] r0 = ua.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18584a = r0
                ua.g r1 = ua.g.PDF     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18584a     // Catch:{ NoSuchFieldError -> 0x001d }
                ua.g r1 = ua.g.DOCX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18584a     // Catch:{ NoSuchFieldError -> 0x0028 }
                ua.g r1 = ua.g.XLSX     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18584a     // Catch:{ NoSuchFieldError -> 0x0033 }
                ua.g r1 = ua.g.PPTX     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l8.a.b.<clinit>():void");
        }
    }

    public a(View view, z3.c cVar) {
        super(view);
        this.f18580v = cVar;
        this.f18577s = (ImageView) view.findViewById(t.lpui_message_image);
        this.f18578t = (ImageView) view.findViewById(t.lpui_message_status_image);
        this.f18579u = new C0262a(view, cVar);
    }

    private void l0(String str) {
        g fileTypeFromExtension = g.getFileTypeFromExtension(str.toLowerCase());
        if (d.b(fileTypeFromExtension)) {
            this.f18582x = true;
            int i10 = b.f18584a[fileTypeFromExtension.ordinal()];
            if (i10 == 1) {
                this.f18581w = s.lp_pdf_thumbnail;
            } else if (i10 == 2) {
                this.f18581w = s.lp_docx_thumbnail;
            } else if (i10 == 3) {
                this.f18581w = s.lp_xlsx_thumbnail;
            } else if (i10 != 4) {
                this.f18581w = s.lp_messaging_ui_icon_image_broken;
            } else {
                this.f18581w = s.lp_pptx_thumbnail;
            }
        } else {
            this.f18582x = false;
        }
    }

    private void m0(Uri uri) {
        int i10;
        j b10 = j.b(this.f18578t.getContext().getResources(), s.lpmessaging_ui_image_light_large, this.f18578t.getContext().getTheme());
        if (!this.f18582x || (i10 = this.f18581w) == 0) {
            i0.a(this.itemView.getContext()).o(new File(uri.getPath())).f(s.lp_messaging_ui_icon_image_broken).s(b10).a().g().k(this.f18577s);
        } else {
            this.f18577s.setImageResource(i10);
        }
    }

    private void o0(Uri uri) {
        c cVar = c.f17176a;
        cVar.a("AmsAgentFileViewHolder", this.f18578t.hashCode() + " setMessageImageNoPlaceholder: displaying imageUri: " + uri.getPath());
        i0.a(this.itemView.getContext()).o(new File(uri.getPath())).f(s.lp_messaging_ui_icon_image_broken).p().a().g().k(this.f18577s);
    }

    public void A() {
        super.A();
        this.f18577s.setImageDrawable((Drawable) null);
        j0((View.OnClickListener) null);
        k0((View.OnLongClickListener) null);
    }

    public void Q() {
        String str;
        String str2;
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_agent);
            if (z3.c.AGENT_IMAGE == this.f18580v) {
                str = context.getResources().getString(y.lp_accessibility_photo);
            } else {
                str = context.getResources().getString(y.lp_accessibility_file);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(", ");
            if (!TextUtils.isEmpty(this.f18669p)) {
                str2 = this.f18669p;
            } else {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(str);
            sb2.append(": ");
            sb2.append(this.f26483d.getText().toString());
            sb2.append(", ");
            sb2.append(this.f26477n);
            C(sb2.toString());
            this.f18577s.setContentDescription(str);
        }
    }

    public void g0(String str, boolean z10) {
        super.g0(str, z10);
        if (TextUtils.isEmpty(str)) {
            this.f26483d.setVisibility(8);
        } else {
            this.f26483d.setVisibility(0);
        }
    }

    public p0 i0() {
        return this.f18579u;
    }

    public void j0(View.OnClickListener onClickListener) {
        ImageView imageView = this.f18577s;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void k0(View.OnLongClickListener onLongClickListener) {
        ImageView imageView = this.f18577s;
        if (imageView != null) {
            imageView.setOnLongClickListener(onLongClickListener);
        }
    }

    public void m(Bundle bundle, n8.d dVar) {
        super.m(bundle, dVar);
        this.f18579u.b(bundle);
        if (!TextUtils.isEmpty(this.f18579u.f18677f)) {
            m0(Uri.parse(this.f18579u.f18677f));
        } else if (!TextUtils.isEmpty(this.f18579u.f18674c) && !this.f18582x) {
            o0(Uri.parse(this.f18579u.f18674c));
        }
        Q();
    }

    public void n0(String str, String str2, e.a aVar, String str3) {
        l0(str3);
        if (!TextUtils.isEmpty(str2)) {
            m0(Uri.parse(str2));
            this.f18579u.c(aVar);
        } else if (TextUtils.isEmpty(str) || this.f18582x) {
            this.f18579u.c(e.a.PREVIEW_ERROR);
            this.f18577s.setImageResource(s.lp_messaging_ui_icon_image_broken);
        } else {
            o0(Uri.parse(str));
            this.f18579u.d(aVar);
        }
    }
}
