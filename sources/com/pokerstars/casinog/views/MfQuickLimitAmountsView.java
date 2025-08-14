package com.pokerstars.casinog.views;

import ae.a4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x1;
import com.pokerstars.mf.y7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ze.u;
import ze.v;

public final class MfQuickLimitAmountsView extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a4 f30590a = a4.b(LayoutInflater.from(getContext()), this, true);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<v> f30591b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private v f30592c;

    public MfQuickLimitAmountsView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private final void b() {
        d.K(this, w1.L(y7.e().h("quick-limit-amounts-style")));
    }

    /* access modifiers changed from: private */
    public static final void d(Function1 function1, x1 x1Var, View view) {
        function1.invoke(x1Var);
    }

    public final void c(@NotNull String str, @NotNull List<x1> list, @NotNull Function1<? super x1, Unit> function1) {
        this.f30590a.f19226d.setText(str);
        for (x1 x1Var : list) {
            v vVar = new v(getContext());
            vVar.setup(x1Var);
            vVar.setOnClickListener(new u(function1, x1Var));
            this.f30591b.add(vVar);
            this.f30590a.f19224b.addView(vVar, new LinearLayoutCompat.a(0, -2, 1.0f));
        }
    }

    public final void e(@NotNull String str) {
        String str2;
        String str3;
        x1 limit;
        v vVar = this.f30592c;
        if (vVar == null || (limit = vVar.getLimit()) == null) {
            str2 = null;
        } else {
            str2 = limit.b();
        }
        if (!Intrinsics.a(str2, str)) {
            v vVar2 = this.f30592c;
            if (vVar2 != null) {
                vVar2.b();
            }
            this.f30592c = null;
            for (v vVar3 : this.f30591b) {
                x1 limit2 = vVar3.getLimit();
                if (limit2 != null) {
                    str3 = limit2.b();
                } else {
                    str3 = null;
                }
                if (Intrinsics.a(str3, str)) {
                    this.f30592c = vVar3;
                    vVar3.c();
                }
            }
        }
    }
}
