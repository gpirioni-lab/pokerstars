package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

public final class a extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private final int f4686a;

    /* renamed from: b  reason: collision with root package name */
    private final l f4687b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4688c;

    public a(int i10, @NonNull l lVar, int i11) {
        this.f4686a = i10;
        this.f4687b = lVar;
        this.f4688c = i11;
    }

    public void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f4686a);
        this.f4687b.R(this.f4688c, bundle);
    }
}
