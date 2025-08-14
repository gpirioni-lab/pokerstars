package com.liveperson.lpappointmentscheduler.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.a;
import ga.f;
import ga.g;
import ka.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u0013\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/liveperson/lpappointmentscheduler/views/LPAppointmentDateView;", "Landroid/widget/FrameLayout;", "Lka/d;", "day", "", "setDate", "a", "Landroid/view/View$OnClickListener;", "listener", "setClickListener", "", "isActive", "setActive", "", "other", "equals", "", "hashCode", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "dayText", "b", "Lka/d;", "currentDay", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class LPAppointmentDateView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final AppCompatTextView f21012a;

    /* renamed from: b  reason: collision with root package name */
    private d f21013b;

    public LPAppointmentDateView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LPAppointmentDateView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void a() {
        this.f21012a.setTextColor(a.getColor(getContext(), f.lp_appointment_week_day_inactive_text_color));
    }

    public boolean equals(Object obj) {
        if (obj == null || !Intrinsics.a(n0.b(obj.getClass()), n0.b(LPAppointmentDateView.class)) || !la.a.f26490b.h(this.f21013b.a(), ((LPAppointmentDateView) obj).f21013b.a())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.f21012a.hashCode() * 31) + this.f21013b.hashCode();
    }

    public final void setActive(boolean z10) {
        Drawable drawable;
        AppCompatTextView appCompatTextView = this.f21012a;
        if (z10) {
            drawable = getContext().getDrawable(g.lp_selected_appointment_date_bg);
        } else {
            drawable = null;
        }
        appCompatTextView.setBackground(drawable);
    }

    public final void setClickListener(@NotNull View.OnClickListener onClickListener) {
        this.f21012a.setOnClickListener(onClickListener);
    }

    public final void setDate(@NotNull d dVar) {
        this.f21013b = dVar;
        this.f21012a.setText(String.valueOf(dVar.a().get(5)));
    }

    public LPAppointmentDateView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Object systemService = context.getSystemService("layout_inflater");
        if (systemService != null) {
            this.f21012a = ia.d.b((LayoutInflater) systemService, this, true).f26111b;
            return;
        }
        throw new z("null cannot be cast to non-null type android.view.LayoutInflater");
    }
}
