package com.sumsub.nfc;

import com.sumsub.log.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¨\u0006\f"}, d2 = {"Lcom/sumsub/nfc/b;", "", "", "tag", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f32631a = new b();

    private b() {
    }

    public static /* synthetic */ void a(b bVar, String str, String str2, Exception exc, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            exc = null;
        }
        bVar.a(str, str2, exc);
    }

    public final void a(@NotNull String str, @NotNull String str2, Exception exc) {
        a.f32454a.a("SumSubNfc").d(str, str2, exc);
    }
}
