package ia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.liveperson.lpappointmentscheduler.views.CustomButton;
import com.liveperson.lpappointmentscheduler.views.CustomTextView;
import com.liveperson.lpappointmentscheduler.views.LPAppointmentWeekDayView;
import com.liveperson.lpappointmentscheduler.views.LPAppointmentWeekView;
import ga.i;
import j3.a;

public final class b implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f26096a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f26097b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f26098c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f26099d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LPAppointmentWeekView f26100e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CustomButton f26101f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f26102g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final View f26103h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final CustomTextView f26104i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final CustomTextView f26105j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final CustomTextView f26106k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final LPAppointmentWeekDayView f26107l;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull LPAppointmentWeekView lPAppointmentWeekView, @NonNull CustomButton customButton, @NonNull ImageView imageView, @NonNull View view, @NonNull CustomTextView customTextView, @NonNull CustomTextView customTextView2, @NonNull CustomTextView customTextView3, @NonNull LPAppointmentWeekDayView lPAppointmentWeekDayView) {
        this.f26096a = constraintLayout;
        this.f26097b = recyclerView;
        this.f26098c = constraintLayout2;
        this.f26099d = constraintLayout3;
        this.f26100e = lPAppointmentWeekView;
        this.f26101f = customButton;
        this.f26102g = imageView;
        this.f26103h = view;
        this.f26104i = customTextView;
        this.f26105j = customTextView2;
        this.f26106k = customTextView3;
        this.f26107l = lPAppointmentWeekDayView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003a, code lost:
        r0 = ga.h.f25388k;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ia.b a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = ga.h.appointment_list
            android.view.View r1 = r15.findViewById(r0)
            r4 = r1
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            if (r4 == 0) goto L_0x0076
            int r0 = ga.h.appointmentSchedulerHeader
            android.view.View r1 = r15.findViewById(r0)
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x0076
            r6 = r15
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            int r0 = ga.h.appointmentWeekView
            android.view.View r1 = r15.findViewById(r0)
            r7 = r1
            com.liveperson.lpappointmentscheduler.views.LPAppointmentWeekView r7 = (com.liveperson.lpappointmentscheduler.views.LPAppointmentWeekView) r7
            if (r7 == 0) goto L_0x0076
            int r0 = ga.h.buttonConfirm
            android.view.View r1 = r15.findViewById(r0)
            r8 = r1
            com.liveperson.lpappointmentscheduler.views.CustomButton r8 = (com.liveperson.lpappointmentscheduler.views.CustomButton) r8
            if (r8 == 0) goto L_0x0076
            int r0 = ga.h.f25387i
            android.view.View r1 = r15.findViewById(r0)
            r9 = r1
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x0076
            int r0 = ga.h.f25388k
            android.view.View r10 = r15.findViewById(r0)
            if (r10 == 0) goto L_0x0076
            int r0 = ga.h.headerDate
            android.view.View r1 = r15.findViewById(r0)
            r11 = r1
            com.liveperson.lpappointmentscheduler.views.CustomTextView r11 = (com.liveperson.lpappointmentscheduler.views.CustomTextView) r11
            if (r11 == 0) goto L_0x0076
            int r0 = ga.h.headerTitle
            android.view.View r1 = r15.findViewById(r0)
            r12 = r1
            com.liveperson.lpappointmentscheduler.views.CustomTextView r12 = (com.liveperson.lpappointmentscheduler.views.CustomTextView) r12
            if (r12 == 0) goto L_0x0076
            int r0 = ga.h.weekDateView
            android.view.View r1 = r15.findViewById(r0)
            r13 = r1
            com.liveperson.lpappointmentscheduler.views.CustomTextView r13 = (com.liveperson.lpappointmentscheduler.views.CustomTextView) r13
            if (r13 == 0) goto L_0x0076
            int r0 = ga.h.weekView
            android.view.View r1 = r15.findViewById(r0)
            r14 = r1
            com.liveperson.lpappointmentscheduler.views.LPAppointmentWeekDayView r14 = (com.liveperson.lpappointmentscheduler.views.LPAppointmentWeekDayView) r14
            if (r14 == 0) goto L_0x0076
            ia.b r15 = new ia.b
            r2 = r15
            r3 = r6
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r15
        L_0x0076:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ia.b.a(android.view.View):ia.b");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(i.appointment_scheduler_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f26096a;
    }
}
