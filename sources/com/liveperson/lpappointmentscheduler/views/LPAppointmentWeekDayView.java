package com.liveperson.lpappointmentscheduler.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import ga.e;
import ga.h;
import ga.i;
import ja.b;
import java.util.List;
import kotlin.Metadata;
import la.a;
import org.jetbrains.annotations.NotNull;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\r"}, d2 = {"Lcom/liveperson/lpappointmentscheduler/views/LPAppointmentWeekDayView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "a", "", "Z", "isRightToLeft", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class LPAppointmentWeekDayView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f21014a = getResources().getBoolean(e.lp_appointment_is_right_to_left);

    public LPAppointmentWeekDayView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    private final void a(Context context, AttributeSet attributeSet) {
        View inflate = LayoutInflater.from(context).inflate(i.lp_appointment_calendar_week_days_layout, this, true);
        if (inflate != null) {
            LinearLayout linearLayout = (LinearLayout) ((LinearLayout) inflate).findViewById(h.f25389n);
            List<String> d10 = a.f26490b.d(context);
            b.f26250b.b("LPAppointmentWeekDayView", "Setting week day titles (S, M, T....");
            for (int i10 = 0; i10 <= 6; i10++) {
                View childAt = linearLayout.getChildAt(i10);
                if (childAt instanceof AppCompatTextView) {
                    ((AppCompatTextView) childAt).setText(d10.get((a.f26490b.g() + i10) % 7));
                } else {
                    b.f26250b.c("LPAppointmentWeekDayView", "Failed to set week day title.Child element is not of type AppCompatTextView");
                }
            }
            return;
        }
        throw new z("null cannot be cast to non-null type android.widget.LinearLayout");
    }
}
