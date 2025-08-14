package jf;

import android.os.Bundle;
import ee.b;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class y extends a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f39004d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f39005c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public y(@NotNull String str, a.C0674a aVar) {
        super(aVar);
        this.f39005c = str;
    }

    public void m() {
        Bundle bundle = new Bundle();
        bundle.putString("cred_url", this.f39005c);
        b.S.h(b.a.MODE_NEM_ID, bundle);
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }

    public boolean p() {
        l.f38944o.a().z0(new x(l()), false);
        return true;
    }
}
