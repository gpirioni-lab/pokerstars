package com.liveperson.lpdatepicker.calendar.views;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import na.b;
import na.h;
import oa.c;
import org.jetbrains.annotations.NotNull;
import pa.a;
import pa.f;
import pa.i;
import pa.j;
import pa.l;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH\u0002J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\u0010\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018R\u0016\u0010\u001d\u001a\u00020\u00018\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00018\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\r\u0010 R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010&¨\u0006+"}, d2 = {"Lcom/liveperson/lpdatepicker/calendar/views/LPDateRangeMonthView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "f", "g", "Ljava/util/Calendar;", "selectedDate", "setSelectedDate", "month", "c", "Lcom/liveperson/lpdatepicker/calendar/views/LPCustomDateView;", "customDateView", "date", "e", "h", "Lpa/j;", "calendarListener", "setCalendarListener", "Loa/c;", "calendarStyleAttr", "Lpa/i;", "dateRangeCalendarManager", "d", "a", "Landroid/widget/LinearLayout;", "llDaysContainer", "b", "llTitleWeekContainer", "Ljava/util/Calendar;", "currentCalendarMonth", "Loa/c;", "Lpa/j;", "Lpa/i;", "Lpa/l$c;", "Lpa/l$c;", "mOnDateClickListener", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class LPDateRangeMonthView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private LinearLayout f21083a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f21084b;

    /* renamed from: c  reason: collision with root package name */
    private Calendar f21085c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public c f21086d;

    /* renamed from: e  reason: collision with root package name */
    private j f21087e;

    /* renamed from: f  reason: collision with root package name */
    private i f21088f;

    /* renamed from: g  reason: collision with root package name */
    private final l.c f21089g = new a(this);

    public LPDateRangeMonthView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f(context, attributeSet);
    }

    private final void c(Calendar calendar) {
        h();
        Object clone = calendar.clone();
        if (clone != null) {
            Calendar calendar2 = (Calendar) clone;
            this.f21085c = calendar2;
            calendar2.set(5, 1);
            f.d(this.f21085c, a.NONE);
            List<String> d10 = b.f27147a.d(getContext());
            int i10 = 0;
            while (i10 <= 6) {
                View childAt = this.f21084b.getChildAt(i10);
                if (childAt != null) {
                    ((AppCompatTextView) childAt).setText(d10.get((this.f21086d.i() + i10) % 7));
                    i10++;
                } else {
                    throw new z("null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
                }
            }
            int i11 = calendar.get(7) - this.f21086d.i();
            if (i11 < 1) {
                i11 += 7;
            }
            calendar.add(5, (-i11) + 1);
            int childCount = this.f21083a.getChildCount();
            int i12 = 0;
            while (i12 < childCount) {
                View childAt2 = this.f21083a.getChildAt(i12);
                if (childAt2 != null) {
                    LinearLayout linearLayout = (LinearLayout) childAt2;
                    int i13 = 0;
                    while (i13 <= 6) {
                        View childAt3 = linearLayout.getChildAt(i13);
                        if (childAt3 != null) {
                            e((LPCustomDateView) childAt3, calendar);
                            calendar.add(5, 1);
                            i13++;
                        } else {
                            throw new z("null cannot be cast to non-null type com.liveperson.lpdatepicker.calendar.views.LPCustomDateView");
                        }
                    }
                    i12++;
                } else {
                    throw new z("null cannot be cast to non-null type android.widget.LinearLayout");
                }
            }
            return;
        }
        throw new z("null cannot be cast to non-null type java.util.Calendar");
    }

    private final void e(LPCustomDateView lPCustomDateView, Calendar calendar) {
        l.b bVar;
        lPCustomDateView.setDateText(String.valueOf(calendar.get(5)));
        lPCustomDateView.setDateStyleAttributes(this.f21086d);
        lPCustomDateView.setDateClickListener(this.f21089g);
        Typeface fonts = this.f21086d.getFonts();
        if (fonts != null) {
            lPCustomDateView.setTypeface(fonts);
        }
        if (this.f21085c.get(2) != calendar.get(2)) {
            bVar = l.b.HIDDEN;
        } else {
            i.a a10 = this.f21088f.a(calendar);
            if (a10 == i.a.START_DATE) {
                bVar = l.b.START;
            } else if (a10 == i.a.LAST_DATE) {
                bVar = l.b.END;
            } else if (a10 == i.a.START_END_SAME) {
                bVar = l.b.START_END_SAME;
            } else if (a10 == i.a.IN_SELECTED_RANGE) {
                bVar = l.b.MIDDLE;
            } else if (this.f21088f.f(calendar)) {
                bVar = l.b.SELECTABLE;
            } else {
                bVar = l.b.DISABLE;
            }
        }
        lPCustomDateView.k(bVar);
        lPCustomDateView.setTag(Long.valueOf(l.f27644e0.a(calendar)));
    }

    private final void f(Context context, AttributeSet attributeSet) {
        View inflate = LayoutInflater.from(context).inflate(na.i.lp_layout_calendar_month, this, true);
        if (inflate != null) {
            LinearLayout linearLayout = (LinearLayout) inflate;
            this.f21083a = (LinearLayout) linearLayout.findViewById(h.llDaysContainer);
            this.f21084b = (LinearLayout) linearLayout.findViewById(h.f27151q);
            g();
            return;
        }
        throw new z("null cannot be cast to non-null type android.widget.LinearLayout");
    }

    private final void g() {
    }

    private final void h() {
        int childCount = this.f21084b.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = this.f21084b.getChildAt(i10);
            if (childAt != null) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) childAt;
                appCompatTextView.setTypeface(this.f21086d.getFonts());
                appCompatTextView.setTextSize(0, this.f21086d.p());
                appCompatTextView.setTextColor(this.f21086d.o());
                i10++;
            } else {
                throw new z("null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0095  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setSelectedDate(java.util.Calendar r8) {
        /*
            r7 = this;
            oa.c r0 = r7.f21086d
            oa.c$a r0 = r0.j()
            pa.i r1 = r7.f21088f
            java.util.Calendar r1 = r1.e()
            pa.i r2 = r7.f21088f
            java.util.Calendar r2 = r2.c()
            int[] r3 = pa.h.f27643a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            r3 = 1
            java.lang.String r4 = "null cannot be cast to non-null type java.util.Calendar"
            if (r0 == r3) goto L_0x0041
            r3 = 2
            if (r0 == r3) goto L_0x0064
            r3 = 3
            if (r0 == r3) goto L_0x0028
            r8 = r1
        L_0x0026:
            r0 = r2
            goto L_0x007e
        L_0x0028:
            java.lang.Object r0 = r8.clone()
            if (r0 == 0) goto L_0x003b
            java.util.Calendar r0 = (java.util.Calendar) r0
            r1 = 5
            oa.c r2 = r7.f21086d
            int r2 = r2.k()
            r0.add(r1, r2)
            goto L_0x007e
        L_0x003b:
            sk.z r8 = new sk.z
            r8.<init>(r4)
            throw r8
        L_0x0041:
            if (r1 == 0) goto L_0x0045
            if (r2 != 0) goto L_0x0052
        L_0x0045:
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r8, r1)
            if (r0 != 0) goto L_0x009f
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r8, r2)
            if (r0 == 0) goto L_0x0052
            goto L_0x009f
        L_0x0052:
            if (r1 == 0) goto L_0x007a
            if (r2 != 0) goto L_0x007a
            pa.l$a r0 = pa.l.f27644e0
            long r2 = r0.a(r1)
            long r5 = r0.a(r8)
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0066
        L_0x0064:
            r0 = r8
            goto L_0x007e
        L_0x0066:
            if (r0 <= 0) goto L_0x0077
            java.lang.Object r0 = r1.clone()
            if (r0 == 0) goto L_0x0071
            java.util.Calendar r0 = (java.util.Calendar) r0
            goto L_0x007e
        L_0x0071:
            sk.z r8 = new sk.z
            r8.<init>(r4)
            throw r8
        L_0x0077:
            r0 = r8
            r8 = r1
            goto L_0x007e
        L_0x007a:
            if (r2 != 0) goto L_0x007d
            goto L_0x0026
        L_0x007d:
            r0 = 0
        L_0x007e:
            pa.i r1 = r7.f21088f
            r1.b(r8, r0)
            java.util.Calendar r1 = r7.f21085c
            r7.c(r1)
            if (r0 == 0) goto L_0x0095
            pa.j r1 = r7.f21087e
            if (r1 != 0) goto L_0x0091
            kotlin.jvm.internal.Intrinsics.j()
        L_0x0091:
            r1.b(r8, r0)
            goto L_0x009f
        L_0x0095:
            pa.j r0 = r7.f21087e
            if (r0 != 0) goto L_0x009c
            kotlin.jvm.internal.Intrinsics.j()
        L_0x009c:
            r0.a(r8)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liveperson.lpdatepicker.calendar.views.LPDateRangeMonthView.setSelectedDate(java.util.Calendar):void");
    }

    public final void d(@NotNull c cVar, @NotNull Calendar calendar, @NotNull i iVar) {
        this.f21086d = cVar;
        Object clone = calendar.clone();
        if (clone != null) {
            Calendar calendar2 = (Calendar) clone;
            this.f21085c = calendar2;
            this.f21088f = iVar;
            c(calendar2);
            return;
        }
        throw new z("null cannot be cast to non-null type java.util.Calendar");
    }

    public final void setCalendarListener(j jVar) {
        this.f21087e = jVar;
    }
}
