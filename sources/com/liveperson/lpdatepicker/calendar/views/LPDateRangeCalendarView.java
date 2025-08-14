package com.liveperson.lpdatepicker.calendar.views;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import na.h;
import na.i;
import oa.c;
import org.jetbrains.annotations.NotNull;
import pa.j;
import pa.k;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001$B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b<\u0010=J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0018H\u0016J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0016J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0015H\u0016R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\b\u0010(R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b \u0010+R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b6\u00105R$\u00108\u001a\u0002072\u0006\u00108\u001a\u0002078V@VX\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/liveperson/lpdatepicker/calendar/views/LPDateRangeCalendarView;", "Landroid/widget/LinearLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "b", "Loa/c$a;", "dateSelectionMode", "setSelectMode", "Lpa/k;", "listener", "setOnPageChangeListener", "Lpa/j;", "calendarListener", "setCalendarListener", "Landroid/graphics/Typeface;", "fonts", "setFonts", "", "offset", "setWeekOffset", "Ljava/util/Calendar;", "startMonth", "endMonth", "d", "calendar", "setCurrentMonth", "startDate", "endDate", "c", "numberOfDaysSelection", "setFixedDaysSelection", "Lpa/b;", "a", "Lpa/b;", "adapterCalendarMonths", "Ljava/util/Locale;", "Ljava/util/Locale;", "locale", "Landroidx/viewpager/widget/ViewPager;", "Landroidx/viewpager/widget/ViewPager;", "vpCalendar", "Loa/c;", "Loa/c;", "calendarStyleAttr", "Lpa/c;", "e", "Lpa/c;", "mDateRangeCalendarManager", "getStartDate", "()Ljava/util/Calendar;", "getEndDate", "", "isEditable", "()Z", "setEditable", "(Z)V", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "f", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class LPDateRangeCalendarView extends LinearLayout {

    /* renamed from: f  reason: collision with root package name */
    public static final a f21075f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private pa.b f21076a;

    /* renamed from: b  reason: collision with root package name */
    private Locale f21077b;

    /* renamed from: c  reason: collision with root package name */
    private ViewPager f21078c;

    /* renamed from: d  reason: collision with root package name */
    private c f21079d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public pa.c f21080e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/liveperson/lpdatepicker/calendar/views/LPDateRangeCalendarView$a;", "", "", "TOTAL_ALLOWED_MONTHS", "I", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/liveperson/lpdatepicker/calendar/views/LPDateRangeCalendarView$b", "Landroidx/viewpager/widget/ViewPager$j;", "", "position", "", "positionOffset", "positionOffsetPixels", "", "onPageScrolled", "onPageSelected", "state", "onPageScrollStateChanged", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements ViewPager.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LPDateRangeCalendarView f21081a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f21082b;

        b(LPDateRangeCalendarView lPDateRangeCalendarView, k kVar) {
            this.f21081a = lPDateRangeCalendarView;
            this.f21082b = kVar;
        }

        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
        }

        public void onPageSelected(int i10) {
            this.f21082b.a(this.f21081a.f21080e.d().get(i10));
        }
    }

    public LPDateRangeCalendarView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    private final void b(Context context, AttributeSet attributeSet) {
        this.f21077b = context.getResources().getConfiguration().locale;
        this.f21079d = new oa.b(context, attributeSet);
        LayoutInflater.from(context).inflate(i.lp_layout_calendar_container, this, true);
        this.f21078c = (ViewPager) findViewById(h.vpCalendar);
        Object clone = Calendar.getInstance().clone();
        if (clone != null) {
            Calendar calendar = (Calendar) clone;
            calendar.add(2, -30);
            Object clone2 = Calendar.getInstance().clone();
            if (clone2 != null) {
                Calendar calendar2 = (Calendar) clone2;
                calendar2.add(2, 30);
                pa.c cVar = new pa.c(calendar, calendar2, this.f21079d);
                this.f21080e = cVar;
                this.f21076a = new pa.b(context, cVar, this.f21079d);
                this.f21078c.setAdapter(this.f21076a);
                this.f21078c.setOffscreenPageLimit(0);
                this.f21078c.setCurrentItem(30);
                return;
            }
            throw new z("null cannot be cast to non-null type java.util.Calendar");
        }
        throw new z("null cannot be cast to non-null type java.util.Calendar");
    }

    public void c(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        this.f21080e.i(calendar, calendar2);
        this.f21076a.k();
    }

    public void d(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        this.f21080e.j(calendar, calendar2);
        this.f21076a.k();
        this.f21078c.setCurrentItem(0);
    }

    public Calendar getEndDate() {
        return this.f21080e.c();
    }

    public Calendar getStartDate() {
        return this.f21080e.e();
    }

    public void setCalendarListener(@NotNull j jVar) {
        this.f21076a.y(jVar);
    }

    public void setCurrentMonth(@NotNull Calendar calendar) {
        this.f21078c.setCurrentItem(this.f21080e.g(calendar));
    }

    public void setEditable(boolean z10) {
        this.f21076a.z(z10);
    }

    public void setFixedDaysSelection(int i10) {
        this.f21079d.d(i10);
        this.f21076a.x();
    }

    public void setFonts(@NotNull Typeface typeface) {
        this.f21079d.c(typeface);
        this.f21076a.x();
    }

    public final void setOnPageChangeListener(@NotNull k kVar) {
        this.f21078c.c(new b(this, kVar));
    }

    public final void setSelectMode(@NotNull c.a aVar) {
        this.f21079d.h(aVar);
    }

    public void setWeekOffset(int i10) {
        this.f21079d.n(i10);
        this.f21076a.x();
    }
}
