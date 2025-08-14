package com.pokerstars.casinog.views;

import ae.f4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import ze.w;

public final class MfSelectionView extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f4 f30593a = f4.c(LayoutInflater.from(getContext()), this, true);

    public MfSelectionView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static /* synthetic */ void c(MfSelectionView mfSelectionView, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        mfSelectionView.b(str, str2);
    }

    /* access modifiers changed from: private */
    public static final void d(Function0 function0, View view) {
        function0.invoke();
    }

    public final void b(String str, String str2) {
        this.f30593a.f19473e.setText(str);
        this.f30593a.f19471c.setText(str2);
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f30593a.b().setEnabled(z10);
    }

    public final void setHint(@NotNull String str) {
        this.f30593a.f19472d.setText(str);
    }

    public final void setLabelSelected(boolean z10) {
        this.f30593a.f19473e.setAlpha(z10 ? 1.0f : 0.5f);
    }

    public final void setOnClickListener(@NotNull Function0<Unit> function0) {
        this.f30593a.b().setOnClickListener(new w(function0));
    }
}
