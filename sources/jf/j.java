package jf;

import android.os.Build;
import android.os.Bundle;
import ee.b;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class j extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f38941c;

    public j(@NotNull String str) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f38941c = str;
    }

    public void j() {
        b.C0359b bVar = b.S;
        b.a aVar = b.a.MODE_FINGERPRINT_ACTIVATE;
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 23) {
            bundle.putString("NEW_PASSWORD", this.f38941c);
        }
        Unit unit = Unit.f39065a;
        bVar.h(aVar, bundle);
    }
}
