package l8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.vectordrawable.graphics.drawable.j;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.z3;
import java.io.File;
import p7.e;
import rb.d;
import s9.i0;
import sa.n0;
import u7.c;
import ua.g;
import y7.s;
import y7.t;
import y7.y;

public class v extends i0 {
    protected ImageView A;
    protected p0 B;
    private int C;
    private boolean D;
    protected z3.c E;
    private RelativeLayout F;

    /* renamed from: z  reason: collision with root package name */
    private ImageView f18701z;

    class a extends p0 {
        a(View view, z3.c cVar) {
            super(view, cVar);
        }

        /* access modifiers changed from: protected */
        public void f() {
            v.this.B.l();
            v.this.B.f18672a.setVisibility(4);
        }

        /* access modifiers changed from: protected */
        public void g() {
            v.this.B.l();
            v.this.B.f18672a.setVisibility(0);
            v.this.B.f18672a.setImageResource(s.lpmessaging_ui_image_download);
        }

        /* access modifiers changed from: protected */
        public void h() {
            v.this.B.f18672a.setVisibility(0);
            v.this.B.k();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18703a;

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
                f18703a = r0
                ua.g r1 = ua.g.PDF     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18703a     // Catch:{ NoSuchFieldError -> 0x001d }
                ua.g r1 = ua.g.DOCX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18703a     // Catch:{ NoSuchFieldError -> 0x0028 }
                ua.g r1 = ua.g.XLSX     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18703a     // Catch:{ NoSuchFieldError -> 0x0033 }
                ua.g r1 = ua.g.PPTX     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l8.v.b.<clinit>():void");
        }
    }

    public v(View view, z3.c cVar) {
        super(view, cVar);
        this.f18701z = (ImageView) view.findViewById(t.lpui_message_image);
        this.A = (ImageView) view.findViewById(t.lpui_message_status_image);
        this.F = (RelativeLayout) view.findViewById(t.lpui_consumer_view_holder);
        this.E = cVar;
        this.B = new a(view, cVar);
    }

    private void u0(String str) {
        g fileTypeFromExtension = g.getFileTypeFromExtension(str.toLowerCase());
        if (d.b(fileTypeFromExtension)) {
            this.D = true;
            int i10 = b.f18703a[fileTypeFromExtension.ordinal()];
            if (i10 == 1) {
                this.C = s.lp_pdf_thumbnail;
            } else if (i10 == 2) {
                this.C = s.lp_docx_thumbnail;
            } else if (i10 == 3) {
                this.C = s.lp_xlsx_thumbnail;
            } else if (i10 != 4) {
                this.C = s.lp_messaging_ui_icon_image_broken;
            } else {
                this.C = s.lp_pptx_thumbnail;
            }
        } else {
            this.D = false;
        }
    }

    private void v0(Uri uri) {
        int i10;
        try {
            j b10 = j.b(this.A.getContext().getResources(), s.lpmessaging_ui_image_light_large, this.A.getContext().getTheme());
            if (!this.D || (i10 = this.C) == 0) {
                i0.a(this.itemView.getContext()).o(new File(uri.getPath())).f(s.lp_messaging_ui_icon_image_broken).s(b10).a().g().k(this.f18701z);
            } else {
                this.f18701z.setImageResource(i10);
            }
        } catch (Exception e10) {
            c.f17176a.e("AmsConsumerFileViewHolder", r7.a.ERR_00000112, "Failed to set message image: ", e10);
        }
    }

    private void x0(Uri uri) {
        int i10;
        if (!this.D || (i10 = this.C) == 0) {
            c cVar = c.f17176a;
            cVar.a("AmsConsumerFileViewHolder", "At setMessageImageNoPlaceholder: " + this.D + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.C);
            i0.a(this.itemView.getContext()).o(new File(uri.getPath())).f(s.lp_messaging_ui_icon_image_broken).p().a().g().k(this.f18701z);
            return;
        }
        this.f18701z.setImageResource(i10);
    }

    public void A() {
        super.A();
        s0((View.OnClickListener) null);
        t0((View.OnLongClickListener) null);
        this.f18701z.setImageDrawable((Drawable) null);
    }

    public void Q() {
        String str;
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_you);
            if (this.E == z3.c.CONSUMER_DOCUMENT) {
                str = context.getResources().getString(y.lp_accessibility_file);
            } else {
                str = context.getResources().getString(y.lp_accessibility_photo);
            }
            C(string + ", " + str + ": " + this.f26483d.getText().toString() + ", " + this.f26477n + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + d0());
            this.f18701z.setContentDescription(str);
            this.f18629q.setContentDescription(context.getResources().getString(y.lp_accessibility_resend) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str);
        }
    }

    /* access modifiers changed from: protected */
    public int l0(n8.d dVar, z3.c cVar) {
        return n0.b().a().F0(dVar.c(), dVar.b(), this.B.f18673b, cVar, false);
    }

    public void m(Bundle bundle, n8.d dVar) {
        super.m(bundle, dVar);
        this.B.b(bundle);
        c cVar = c.f17176a;
        cVar.a("AmsConsumerFileViewHolder", "File type: " + this.B.f18676e);
        if (!TextUtils.isEmpty(this.B.f18676e)) {
            u0(this.B.f18676e);
        }
        if (!TextUtils.isEmpty(this.B.f18677f)) {
            v0(Uri.parse(this.B.f18677f));
        } else if (!TextUtils.isEmpty(this.B.f18674c)) {
            x0(Uri.parse(this.B.f18674c));
        }
    }

    public void n0(String str, boolean z10) {
        super.n0(str, z10);
        if (TextUtils.isEmpty(str)) {
            this.f26483d.setVisibility(8);
        } else {
            this.f26483d.setVisibility(0);
        }
    }

    public p0 r0() {
        return this.B;
    }

    public void s0(View.OnClickListener onClickListener) {
        ImageView imageView = this.f18701z;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        RelativeLayout relativeLayout = this.F;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(onClickListener);
        }
    }

    public void t0(View.OnLongClickListener onLongClickListener) {
        ImageView imageView = this.f18701z;
        if (imageView != null) {
            imageView.setOnLongClickListener(onLongClickListener);
        }
        RelativeLayout relativeLayout = this.F;
        if (relativeLayout != null) {
            relativeLayout.setOnLongClickListener(onLongClickListener);
        }
    }

    public void w0(String str, String str2, e.a aVar, String str3) {
        Uri uri;
        u0(str3);
        if (!TextUtils.isEmpty(str2) || this.D) {
            if (TextUtils.isEmpty(str2)) {
                uri = null;
            } else {
                uri = Uri.parse(str2);
            }
            v0(uri);
            this.B.c(aVar);
        } else if (!TextUtils.isEmpty(str)) {
            v0(Uri.parse(str));
            this.B.d(aVar);
        } else {
            this.B.c(e.a.PREVIEW_ERROR);
            this.f18701z.setImageResource(s.lp_messaging_ui_icon_image_broken);
        }
    }
}
