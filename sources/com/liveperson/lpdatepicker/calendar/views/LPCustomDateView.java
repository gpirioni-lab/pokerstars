package com.liveperson.lpdatepicker.calendar.views;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import na.d;
import na.g;
import na.h;
import na.i;
import oa.b;
import oa.c;
import org.jetbrains.annotations.NotNull;
import pa.l;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010X\u001a\u00020W\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y\u0012\b\b\u0002\u0010[\u001a\u00020:¢\u0006\u0004\b\\\u0010]J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u0005H\u0002R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u0016\u0010,\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u00101R\"\u00109\u001a\u0002038\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0012\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010@\u001a\u00020:8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010C\u001a\u00020:8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010;\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R\"\u0010F\u001a\u00020:8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010;\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\"\u0010J\u001a\u00020:8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bG\u0010;\u001a\u0004\bH\u0010=\"\u0004\bI\u0010?R\"\u0010N\u001a\u00020:8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bK\u0010;\u001a\u0004\bL\u0010=\"\u0004\bM\u0010?R\"\u0010R\u001a\u00020:8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bO\u0010;\u001a\u0004\bP\u0010=\"\u0004\bQ\u0010?R\u0014\u0010V\u001a\u00020S8\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006^"}, d2 = {"Lcom/liveperson/lpdatepicker/calendar/views/LPCustomDateView;", "Landroid/widget/FrameLayout;", "Lpa/l;", "", "date", "", "setDateText", "Loa/c;", "attr", "setDateStyleAttributes", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "Ljava/util/Calendar;", "setDateTag", "Lpa/l$b;", "dateState", "k", "h", "Lpa/l$c;", "listener", "setDateClickListener", "e", "c", "d", "state", "g", "i", "j", "f", "Landroidx/appcompat/widget/AppCompatTextView;", "a", "Landroidx/appcompat/widget/AppCompatTextView;", "tvDate", "Landroid/view/View;", "b", "Landroid/view/View;", "strip", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "simpleDateFormat", "Lpa/l$c;", "onDateClickListener", "Lpa/l$b;", "mDateState", "", "Z", "isRightToLeft", "Loa/b;", "Loa/b;", "defCalendarStyleAttr", "", "F", "getDateTextSize", "()F", "setDateTextSize", "(F)V", "dateTextSize", "", "I", "getDefaultDateColor", "()I", "setDefaultDateColor", "(I)V", "defaultDateColor", "getDisableDateColor", "setDisableDateColor", "disableDateColor", "getSelectedDateCircleColor", "setSelectedDateCircleColor", "selectedDateCircleColor", "l", "getSelectedDateColor", "setSelectedDateColor", "selectedDateColor", "m", "getRangeDateColor", "setRangeDateColor", "rangeDateColor", "n", "getStripColor", "setStripColor", "stripColor", "Landroid/view/View$OnClickListener;", "o", "Landroid/view/View$OnClickListener;", "mViewClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class LPCustomDateView extends FrameLayout implements l {

    /* renamed from: a  reason: collision with root package name */
    private final AppCompatTextView f21059a;

    /* renamed from: b  reason: collision with root package name */
    private final View f21060b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final SimpleDateFormat f21061c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public l.c f21062d;

    /* renamed from: e  reason: collision with root package name */
    private l.b f21063e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f21064f;

    /* renamed from: g  reason: collision with root package name */
    private final b f21065g;

    /* renamed from: h  reason: collision with root package name */
    private float f21066h;

    /* renamed from: i  reason: collision with root package name */
    private int f21067i;

    /* renamed from: j  reason: collision with root package name */
    private int f21068j;

    /* renamed from: k  reason: collision with root package name */
    private int f21069k;

    /* renamed from: l  reason: collision with root package name */
    private int f21070l;

    /* renamed from: m  reason: collision with root package name */
    private int f21071m;

    /* renamed from: n  reason: collision with root package name */
    private int f21072n;

    /* renamed from: o  reason: collision with root package name */
    private final View.OnClickListener f21073o;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    static final class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LPCustomDateView f21074a;

        a(LPCustomDateView lPCustomDateView) {
            this.f21074a = lPCustomDateView;
        }

        public final void onClick(View view) {
            Object tag = view.getTag();
            if (tag != null) {
                long longValue = ((Long) tag).longValue();
                if (this.f21074a.f21062d != null) {
                    Calendar instance = Calendar.getInstance();
                    Date date = new Date();
                    try {
                        date = this.f21074a.f21061c.parse(String.valueOf(longValue));
                    } catch (ParseException e10) {
                        e10.printStackTrace();
                    }
                    instance.setTime(date);
                    l.c a10 = this.f21074a.f21062d;
                    if (a10 != null) {
                        a10.a(view, instance);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new z("null cannot be cast to non-null type kotlin.Long");
        }
    }

    public LPCustomDateView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LPCustomDateView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void c() {
        this.f21059a.setBackgroundColor(0);
        this.f21060b.setBackgroundColor(0);
        setBackgroundColor(0);
        this.f21059a.setTextColor(getDisableDateColor());
        setVisibility(0);
        setOnClickListener((View.OnClickListener) null);
    }

    private final void d() {
        this.f21059a.setBackgroundColor(0);
        this.f21060b.setBackgroundColor(0);
        setBackgroundColor(0);
        this.f21059a.setTextColor(getDefaultDateColor());
        setVisibility(0);
        setOnClickListener(this.f21073o);
    }

    private final void e() {
        this.f21059a.setText("");
        this.f21059a.setBackgroundColor(0);
        this.f21060b.setBackgroundColor(0);
        setBackgroundColor(0);
        setVisibility(4);
        setOnClickListener((View.OnClickListener) null);
    }

    private final void f() {
        this.f21059a.setBackgroundColor(0);
        this.f21060b.setBackground(androidx.core.content.a.getDrawable(getContext(), g.lp_range_bg));
        setBackgroundColor(0);
        this.f21059a.setTextColor(getRangeDateColor());
        setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.f21060b.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(0, 0, 0, 0);
            this.f21060b.setLayoutParams(layoutParams2);
            setOnClickListener(this.f21073o);
            return;
        }
        throw new z("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private final void g(l.b bVar) {
        int i10 = pa.g.f27642b[bVar.ordinal()];
        if (i10 == 1) {
            ViewGroup.LayoutParams layoutParams = this.f21060b.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                this.f21060b.setBackgroundColor(0);
                layoutParams2.setMargins(0, 0, 0, 0);
                this.f21060b.setLayoutParams(layoutParams2);
            } else {
                throw new z("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new IllegalArgumentException(bVar + " is an invalid state.");
            } else if (this.f21064f) {
                i();
            } else {
                j();
            }
        } else if (this.f21064f) {
            j();
        } else {
            i();
        }
        this.f21059a.setBackground(androidx.core.content.a.getDrawable(getContext(), g.lp_selected_date_bg));
        setBackgroundColor(0);
        this.f21059a.setTextColor(getSelectedDateColor());
        setVisibility(0);
        setOnClickListener(this.f21073o);
    }

    private final void i() {
        ViewGroup.LayoutParams layoutParams = this.f21060b.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            this.f21060b.setBackground(androidx.core.content.a.getDrawable(getContext(), g.lp_range_bg_left));
            layoutParams2.setMargins(70, 0, 0, 0);
            this.f21060b.setLayoutParams(layoutParams2);
            return;
        }
        throw new z("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private final void j() {
        ViewGroup.LayoutParams layoutParams = this.f21060b.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            this.f21060b.setBackground(androidx.core.content.a.getDrawable(getContext(), g.lp_range_bg_right));
            layoutParams2.setMargins(0, 0, 70, 0);
            this.f21060b.setLayoutParams(layoutParams2);
            return;
        }
        throw new z("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    public float getDateTextSize() {
        return this.f21066h;
    }

    public int getDefaultDateColor() {
        return this.f21067i;
    }

    public int getDisableDateColor() {
        return this.f21068j;
    }

    public int getRangeDateColor() {
        return this.f21071m;
    }

    public int getSelectedDateCircleColor() {
        return this.f21069k;
    }

    public int getSelectedDateColor() {
        return this.f21070l;
    }

    public int getStripColor() {
        return this.f21072n;
    }

    public void h() {
        this.f21059a.setTextSize(0, getDateTextSize());
    }

    public void k(@NotNull l.b bVar) {
        this.f21063e = bVar;
        switch (pa.g.f27641a[bVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
                g(bVar);
                return;
            case 4:
                e();
                return;
            case 5:
                d();
                return;
            case 6:
                c();
                return;
            case 7:
                f();
                return;
            default:
                return;
        }
    }

    public void setDateClickListener(@NotNull l.c cVar) {
        this.f21062d = cVar;
    }

    public void setDateStyleAttributes(@NotNull c cVar) {
        setDisableDateColor(cVar.m());
        setDefaultDateColor(cVar.r());
        setSelectedDateCircleColor(cVar.f());
        setSelectedDateColor(cVar.q());
        setStripColor(cVar.a());
        setRangeDateColor(cVar.g());
        this.f21059a.setTextSize(cVar.l());
        h();
    }

    public void setDateTag(@NotNull Calendar calendar) {
        setTag(Long.valueOf(l.f27644e0.a(calendar)));
    }

    public void setDateText(@NotNull String str) {
        this.f21059a.setText(str);
    }

    public void setDateTextSize(float f10) {
        this.f21066h = f10;
    }

    public void setDefaultDateColor(int i10) {
        this.f21067i = i10;
    }

    public void setDisableDateColor(int i10) {
        this.f21068j = i10;
    }

    public void setRangeDateColor(int i10) {
        this.f21071m = i10;
    }

    public void setSelectedDateCircleColor(int i10) {
        this.f21069k = i10;
    }

    public void setSelectedDateColor(int i10) {
        this.f21070l = i10;
    }

    public void setStripColor(int i10) {
        this.f21072n = i10;
    }

    public void setTypeface(@NotNull Typeface typeface) {
        this.f21059a.setTypeface(typeface);
    }

    public LPCustomDateView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21061c = new SimpleDateFormat("yyyyMMddHHmm", na.b.f27147a.e(context));
        this.f21064f = getResources().getBoolean(d.lp_datepicker_is_right_to_left);
        Object systemService = context.getSystemService("layout_inflater");
        if (systemService != null) {
            ((LayoutInflater) systemService).inflate(i.lp_layout_calendar_day, this, true);
            this.f21059a = (AppCompatTextView) findViewById(h.dayOfMonthText);
            this.f21060b = findViewById(h.viewStrip);
            this.f21063e = l.b.SELECTABLE;
            if (!isInEditMode()) {
                setDateStyleAttributes(b.f27540p.a(context));
                k(this.f21063e);
            }
            b a10 = b.f27540p.a(context);
            this.f21065g = a10;
            this.f21066h = a10.l();
            this.f21067i = a10.r();
            this.f21068j = a10.m();
            this.f21069k = a10.f();
            this.f21070l = a10.q();
            this.f21071m = a10.g();
            this.f21072n = a10.a();
            this.f21073o = new a(this);
            return;
        }
        throw new z("null cannot be cast to non-null type android.view.LayoutInflater");
    }
}
