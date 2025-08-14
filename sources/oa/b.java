package oa;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import na.e;
import na.f;
import na.k;
import oa.c;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u0001\tB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bE\u0010FJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@RX\u000e¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@RX\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\t\u0010\u001cR$\u0010\"\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@RX\u000e¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR$\u0010$\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@RX\u000e¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b#\u0010\u001cR$\u0010'\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@RX\u000e¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001cR$\u0010*\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@RX\u000e¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u001cR$\u0010,\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@RX\u000e¢\u0006\f\n\u0004\b+\u0010\u001a\u001a\u0004\b%\u0010\u001cR$\u00102\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020-8\u0016@RX\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R$\u00105\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020-8\u0016@RX\u000e¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R*\u00106\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00188\u0016@VX\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b7\u00108R\"\u0010=\u001a\u0002098\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b)\u0010:\u001a\u0004\b \u0010;\"\u0004\b\u0011\u0010<R\"\u0010B\u001a\u00020>8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b7\u0010?\u001a\u0004\b.\u0010@\"\u0004\b(\u0010AR*\u0010D\u001a\u00020\u00182\u0006\u0010C\u001a\u00020\u00188\u0016@VX\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b3\u0010\u001c\"\u0004\b\u001e\u00108¨\u0006G"}, d2 = {"Loa/b;", "Loa/c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "B", "Landroid/graphics/Typeface;", "a", "Landroid/graphics/Typeface;", "getFonts", "()Landroid/graphics/Typeface;", "c", "(Landroid/graphics/Typeface;)V", "fonts", "Landroid/graphics/drawable/Drawable;", "b", "Landroid/graphics/drawable/Drawable;", "getHeaderBg", "()Landroid/graphics/drawable/Drawable;", "C", "(Landroid/graphics/drawable/Drawable;)V", "headerBg", "", "<set-?>", "I", "o", "()I", "weekColor", "d", "rangeStripColor", "e", "f", "selectedDateCircleColor", "q", "selectedDateColor", "g", "r", "defaultDateColor", "h", "m", "disableDateColor", "i", "rangeDateColor", "", "j", "F", "p", "()F", "textSizeWeek", "k", "l", "textSizeDate", "weekOffset", "n", "(I)V", "", "Z", "()Z", "(Z)V", "isEditable", "Loa/c$a;", "Loa/c$a;", "()Loa/c$a;", "(Loa/c$a;)V", "dateSelectionMode", "value", "fixedDaysSelectionNumber", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class b implements c {

    /* renamed from: p  reason: collision with root package name */
    public static final a f27540p = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Typeface f27541a;

    /* renamed from: b  reason: collision with root package name */
    private Drawable f27542b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f27543c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f27544d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f27545e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f27546f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f27547g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f27548h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f27549i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public float f27550j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public float f27551k;

    /* renamed from: l  reason: collision with root package name */
    private int f27552l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f27553m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private c.a f27554n;

    /* renamed from: o  reason: collision with root package name */
    private int f27555o;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Loa/b$a;", "", "Landroid/content/Context;", "context", "Loa/b;", "a", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull Context context) {
            b bVar = new b(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
            bVar.f27550j = context.getResources().getDimension(f.text_size_week);
            bVar.f27551k = context.getResources().getDimension(f.text_size_date);
            bVar.f27543c = androidx.core.content.a.getColor(context, e.lp_datepicker_weekday_title_color);
            bVar.f27544d = androidx.core.content.a.getColor(context, e.lp_datepicker_range_bg_color);
            bVar.f27545e = androidx.core.content.a.getColor(context, e.lp_datepicker_selected_date_circle_color);
            bVar.f27546f = androidx.core.content.a.getColor(context, e.lp_datepicker_selected_date_color);
            bVar.f27547g = androidx.core.content.a.getColor(context, e.lp_datepicker_default_date_color);
            bVar.f27549i = androidx.core.content.a.getColor(context, e.lp_datepicker_ranged_date_color);
            bVar.f27548h = androidx.core.content.a.getColor(context, e.lp_datepicker_disable_date_color);
            return bVar;
        }
    }

    public b(@NotNull Context context, AttributeSet attributeSet) {
        this.f27543c = androidx.core.content.a.getColor(context, e.lp_datepicker_weekday_title_color);
        this.f27544d = androidx.core.content.a.getColor(context, e.lp_datepicker_range_bg_color);
        this.f27545e = androidx.core.content.a.getColor(context, e.lp_datepicker_selected_date_circle_color);
        this.f27546f = androidx.core.content.a.getColor(context, e.lp_datepicker_selected_date_color);
        this.f27547g = androidx.core.content.a.getColor(context, e.lp_datepicker_default_date_color);
        this.f27548h = androidx.core.content.a.getColor(context, e.lp_datepicker_disable_date_color);
        this.f27549i = androidx.core.content.a.getColor(context, e.lp_datepicker_ranged_date_color);
        this.f27550j = context.getResources().getDimension(f.text_size_week);
        this.f27551k = context.getResources().getDimension(f.text_size_date);
        this.f27553m = true;
        this.f27554n = c.a.FREE_RANGE;
        this.f27555o = 7;
        if (attributeSet != null) {
            B(context, attributeSet);
        }
    }

    private final void B(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.A, 0, 0);
            try {
                C(obtainStyledAttributes.getDrawable(k.F));
                this.f27543c = obtainStyledAttributes.getColor(k.M, o());
                this.f27544d = obtainStyledAttributes.getColor(k.G, a());
                this.f27545e = obtainStyledAttributes.getColor(k.I, f());
                b(obtainStyledAttributes.getBoolean(k.E, true));
                this.f27550j = obtainStyledAttributes.getDimension(k.L, p());
                this.f27551k = obtainStyledAttributes.getDimension(k.K, l());
                this.f27546f = obtainStyledAttributes.getColor(k.J, q());
                this.f27547g = obtainStyledAttributes.getColor(k.C, r());
                this.f27549i = obtainStyledAttributes.getColor(k.H, g());
                this.f27548h = obtainStyledAttributes.getColor(k.D, m());
                n(obtainStyledAttributes.getColor(k.N, 0));
                h(c.a.values()[obtainStyledAttributes.getInt(k.B, 0)]);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    public void C(Drawable drawable) {
        this.f27542b = drawable;
    }

    public int a() {
        return this.f27544d;
    }

    public void b(boolean z10) {
        this.f27553m = z10;
    }

    public void c(Typeface typeface) {
        this.f27541a = typeface;
    }

    public void d(int i10) {
        if (j() != c.a.FIXED_RANGE) {
            throw new a("Selected date selection mode is not `fixed_range` for `date_selection_mode` attribute in layout.");
        } else if (i10 < 0 || i10 > 365) {
            throw new a("Fixed days can be between 0 to 365.");
        } else {
            this.f27555o = i10;
        }
    }

    public boolean e() {
        return this.f27553m;
    }

    public int f() {
        return this.f27545e;
    }

    public int g() {
        return this.f27549i;
    }

    public Typeface getFonts() {
        return this.f27541a;
    }

    public void h(@NotNull c.a aVar) {
        this.f27554n = aVar;
    }

    public int i() {
        return this.f27552l;
    }

    @NotNull
    public c.a j() {
        return this.f27554n;
    }

    public int k() {
        return this.f27555o;
    }

    public float l() {
        return this.f27551k;
    }

    public int m() {
        return this.f27548h;
    }

    public void n(int i10) {
        if (i10 < 0 || i10 > 6) {
            throw new a("Week offset can only be between 0 to 6. 0->Sun, 1->Mon, 2->Tue, 3->Wed, 4->Thu, 5->Fri, 6->Sat");
        }
        this.f27552l = i10;
    }

    public int o() {
        return this.f27543c;
    }

    public float p() {
        return this.f27550j;
    }

    public int q() {
        return this.f27546f;
    }

    public int r() {
        return this.f27547g;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }
}
