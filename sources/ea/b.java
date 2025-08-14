package ea;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import u9.j;
import v9.c;
import v9.d;
import v9.e;

public abstract class b implements aa.a {

    /* renamed from: a  reason: collision with root package name */
    Context f25164a;

    /* renamed from: b  reason: collision with root package name */
    StringBuilder f25165b;

    /* renamed from: c  reason: collision with root package name */
    e f25166c;

    /* renamed from: d  reason: collision with root package name */
    f f25167d;

    /* renamed from: e  reason: collision with root package name */
    ca.a f25168e;

    /* renamed from: f  reason: collision with root package name */
    ca.b f25169f = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25170a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                x9.b$a[] r0 = x9.b.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f25170a = r0
                x9.b$a r1 = x9.b.a.small     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f25170a     // Catch:{ NoSuchFieldError -> 0x001d }
                x9.b$a r1 = x9.b.a.medium     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f25170a     // Catch:{ NoSuchFieldError -> 0x0028 }
                x9.b$a r1 = x9.b.a.large     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ea.b.a.<clinit>():void");
        }
    }

    b(Context context, ca.a aVar, e eVar, f fVar) {
        this.f25164a = context;
        this.f25168e = aVar;
        this.f25166c = eVar;
        this.f25167d = fVar;
        this.f25165b = new StringBuilder();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(List list, w9.b bVar, View view) {
        i(list, bVar);
    }

    /* access modifiers changed from: protected */
    public void i(List<v9.a> list, w9.b bVar) {
        if (this.f25168e == null) {
            ba.a.f20422b.e("BaseViewBuilderVisitor", "Ignore Structured Content Action performed. Null action listener.");
            return;
        }
        JSONArray k10 = bVar.k();
        for (v9.a next : list) {
            if (next instanceof c) {
                ba.a.f20422b.b("BaseViewBuilderVisitor", "Click instance of LinkAction");
                this.f25168e.b(((c) next).g(), k10);
            } else if (next instanceof d) {
                ba.a.f20422b.b("BaseViewBuilderVisitor", "Click instance of NavigateAction");
                d dVar = (d) next;
                this.f25168e.c(dVar.g(), dVar.h(), k10);
            } else if (next instanceof e) {
                ba.a.f20422b.b("BaseViewBuilderVisitor", "Click instance of PublishTextAction");
                e eVar = (e) next;
                this.f25168e.d(eVar.h(), eVar.g());
            } else if (next instanceof v9.b) {
                ba.a.f20422b.b("BaseViewBuilderVisitor", "Click instance of DatePickerAction");
                this.f25168e.a(((v9.b) next).g());
            } else {
                ba.a aVar = ba.a.f20422b;
                aVar.c("BaseViewBuilderVisitor", "Unknown action detected: " + next);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int j(Context context, int i10) {
        return (int) TypedValue.applyDimension(1, (float) i10, context.getResources().getDisplayMetrics());
    }

    /* access modifiers changed from: protected */
    public String k(View view, String str, String str2, String str3) {
        str2.hashCode();
        char c10 = 65535;
        switch (str2.hashCode()) {
            case -1377687758:
                if (str2.equals("button")) {
                    c10 = 0;
                    break;
                }
                break;
            case 0:
                if (str2.equals("")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3321850:
                if (str2.equals("link")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                str2 = this.f25164a.getString(j.f28418c);
                break;
            case 1:
                str2 = "";
                break;
            case 2:
                str2 = this.f25164a.getString(j.lp_accessibility_sc_link);
                break;
        }
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (!TextUtils.isEmpty(str3) && !Objects.equals(str3, str2)) {
            if (!TextUtils.isEmpty(sb2)) {
                sb2.append(", ");
            }
            sb2.append(str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            if (!TextUtils.isEmpty(sb2)) {
                sb2.append(", ");
            }
            sb2.append(str2);
        }
        if (!TextUtils.isEmpty(sb2)) {
            if (!TextUtils.isEmpty(this.f25165b)) {
                this.f25165b.append(", ");
            }
            this.f25165b.append(sb2);
        }
        view.setContentDescription(sb2);
        return this.f25165b.toString();
    }

    /* access modifiers changed from: package-private */
    public void m(w9.b bVar, View view) {
        List<v9.a> j10 = bVar.j();
        if (j10 == null || j10.isEmpty()) {
            view.setClickable(false);
            view.setLongClickable(false);
            return;
        }
        view.setOnClickListener(new a(this, j10, bVar));
    }

    public void n(ca.b bVar) {
        this.f25169f = bVar;
    }

    /* access modifiers changed from: protected */
    public void o(TextView textView, x9.b bVar, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z11 = textView.getResources().getBoolean(u9.b.f28415b);
        Typeface typeface = textView.getTypeface();
        if (bVar.f() && bVar.g()) {
            i10 = 3;
        } else if (bVar.f()) {
            i10 = 1;
        } else if (bVar.g()) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        textView.setTypeface(typeface, i10);
        int i15 = u9.d.f28416g;
        int i16 = a.f25170a[bVar.d().ordinal()];
        if (i16 != 1) {
            if (i16 == 2) {
                i15 = u9.d.large_text_size;
            } else if (i16 == 3) {
                i15 = u9.d.xlarge_text_size;
            }
        }
        textView.setTextSize(0, this.f25164a.getResources().getDimension(i15));
        GradientDrawable gradientDrawable = (GradientDrawable) textView.getBackground();
        gradientDrawable.mutate();
        if (!z11 || !textView.getResources().getBoolean(u9.b.darkMode_SC_QR_override_colors_from_LE)) {
            if (bVar.e() != null) {
                textView.setTextColor(bVar.e().intValue());
            } else {
                if (z10) {
                    i12 = textView.getResources().getColor(u9.c.sc_buttonElement_text_color);
                } else {
                    i12 = textView.getResources().getColor(u9.c.sc_textElement_text_color);
                }
                textView.setTextColor(i12);
            }
            if (bVar.a() != null) {
                gradientDrawable.setColor(bVar.a().intValue());
                return;
            }
            if (z10) {
                i11 = textView.getResources().getColor(u9.c.sc_buttonElement_background_color);
            } else {
                i11 = textView.getResources().getColor(u9.c.sc_textElement_background_color);
            }
            gradientDrawable.setColor(i11);
            return;
        }
        if (z10) {
            i13 = textView.getResources().getColor(u9.c.sc_buttonElement_text_color);
        } else {
            i13 = textView.getResources().getColor(u9.c.sc_textElement_text_color);
        }
        textView.setTextColor(i13);
        if (z10) {
            i14 = textView.getResources().getColor(u9.c.sc_buttonElement_background_color);
        } else {
            i14 = textView.getResources().getColor(u9.c.sc_textElement_background_color);
        }
        gradientDrawable.setColor(i14);
    }
}
