package com.liveperson.lpdatepicker.calendar.views;

import android.view.View;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import pa.l;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lcom/liveperson/lpdatepicker/calendar/views/a;", "Lpa/l$c;", "Landroid/view/View;", "view", "Ljava/util/Calendar;", "selectedDate", "", "a", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class a implements l.c {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ LPDateRangeMonthView f21090a;

    a(LPDateRangeMonthView lPDateRangeMonthView) {
        this.f21090a = lPDateRangeMonthView;
    }

    public void a(@NotNull View view, @NotNull Calendar calendar) {
        if (this.f21090a.f21086d.e()) {
            this.f21090a.setSelectedDate(calendar);
        }
    }
}
