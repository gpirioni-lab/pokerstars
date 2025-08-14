package com.pokerstars.casinog.views;

import ae.p2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import org.jetbrains.annotations.NotNull;
import we.i;

public final class MfGenderView extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final p2 f30586a = p2.b(LayoutInflater.from(getContext()), this, true);

    /* renamed from: b  reason: collision with root package name */
    private String f30587b;

    /* renamed from: c  reason: collision with root package name */
    private String f30588c;

    public MfGenderView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final void a(boolean z10) {
        String str;
        if (z10) {
            str = this.f30588c;
        } else {
            str = this.f30587b;
        }
        d.K(this, w1.L(y7.e().h(str)));
    }

    public final void b() {
        a(false);
    }

    public final void c() {
        a(true);
        i.e(i.f28681a, this.f30586a.f20022c, (a1) null, 2, (Object) null);
    }

    public final void d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f30586a.f20023d.setText(str);
        this.f30587b = str2;
        this.f30588c = str3;
        b();
    }

    public final String getNormalStyle() {
        return this.f30587b;
    }

    public final String getPressedStyle() {
        return this.f30588c;
    }

    public final void setNormalStyle(String str) {
        this.f30587b = str;
    }

    public final void setPressedStyle(String str) {
        this.f30588c = str;
    }
}
