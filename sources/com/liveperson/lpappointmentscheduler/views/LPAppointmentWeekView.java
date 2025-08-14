package com.liveperson.lpappointmentscheduler.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import ga.h;
import ga.i;
import ga.j;
import ha.c;
import ja.b;
import ka.d;
import ka.e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\b\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002XD¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/liveperson/lpappointmentscheduler/views/LPAppointmentWeekView;", "Landroid/widget/LinearLayout;", "Lma/a;", "", "e", "Landroid/content/Context;", "context", "Lka/a;", "viewModel", "Lka/e;", "lpAppointmentInfo", "d", "Lka/d;", "day", "Lcom/liveperson/lpappointmentscheduler/views/LPAppointmentDateView;", "dateView", "a", "", "Ljava/lang/String;", "TAG", "Landroidx/viewpager/widget/ViewPager;", "b", "Landroidx/viewpager/widget/ViewPager;", "weekDaysViewPager", "Lha/c;", "c", "Lha/c;", "appointmentWeekViewAdapter", "Lka/e;", "Lka/a;", "", "f", "Z", "isRightToLeft", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class LPAppointmentWeekView extends LinearLayout implements ma.a {

    /* renamed from: a  reason: collision with root package name */
    private final String f21015a = "LPAppointmentWeekView";

    /* renamed from: b  reason: collision with root package name */
    private ViewPager f21016b;

    /* renamed from: c  reason: collision with root package name */
    private c f21017c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public e f21018d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ka.a f21019e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f21020f = getResources().getBoolean(ga.e.lp_appointment_is_right_to_left);

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/liveperson/lpappointmentscheduler/views/LPAppointmentWeekView$a", "Landroidx/viewpager/widget/ViewPager$j;", "", "position", "", "positionOffset", "positionOffsetPixels", "", "onPageScrolled", "onPageSelected", "state", "onPageScrollStateChanged", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements ViewPager.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LPAppointmentWeekView f21021a;

        a(LPAppointmentWeekView lPAppointmentWeekView) {
            this.f21021a = lPAppointmentWeekView;
        }

        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
            this.f21021a.f21019e.M(la.a.f26490b.c(this.f21021a.f21018d.j().get(i10).a().get(0).a(), this.f21021a.getContext().getResources().getString(j.lp_appointment_week_date_format), this.f21021a.getContext()));
        }

        public void onPageSelected(int i10) {
        }
    }

    public LPAppointmentWeekView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final void e() {
        this.f21016b.c(new a(this));
    }

    public void a(@NotNull d dVar, @NotNull LPAppointmentDateView lPAppointmentDateView) {
        la.a aVar = la.a.f26490b;
        String c10 = aVar.c(dVar.a(), getContext().getResources().getString(j.lp_appointment_header_date_format), getContext());
        this.f21019e.I(c10, aVar.c(dVar.a(), getContext().getResources().getString(j.lp_appointment_week_date_format), getContext()), aVar.c(dVar.a(), getContext().getResources().getString(j.lp_appointment_available_date_format), getContext()));
        b bVar = b.f26250b;
        String str = this.f21015a;
        bVar.d(str, "onDateSelected: " + c10);
    }

    public final void d(@NotNull Context context, @NotNull ka.a aVar, e eVar) {
        if (eVar != null) {
            this.f21018d = eVar;
        }
        this.f21019e = aVar;
        LayoutInflater.from(context).inflate(i.lp_appointment_week_days_container_layout, this, true);
        ViewPager viewPager = (ViewPager) findViewById(h.weekDaysViewPager);
        this.f21016b = viewPager;
        if (this.f21020f) {
            viewPager.setRotationY(180.0f);
        }
        this.f21017c = new c(context, this.f21018d, this);
        this.f21016b.setAdapter(this.f21017c);
        e();
    }
}
