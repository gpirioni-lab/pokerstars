package com.sumsub.sentry;

import com.sumsub.sns.core.common.u;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;
import wn.n;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0003B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sentry/x;", "", "Lcom/sumsub/sentry/y;", "a", "Lcom/sumsub/sentry/y;", "b", "()Lcom/sumsub/sentry/y;", "header", "", "[B", "()[B", "data", "<init>", "(Lcom/sumsub/sentry/y;[B)V", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class x {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f33006c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final y f33007a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f33008b;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/sumsub/sentry/x$a;", "", "Lcom/sumsub/sentry/z;", "event", "Lcom/sumsub/sentry/x;", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x a(@NotNull z zVar) {
            zn.a a10 = u.a();
            byte[] bytes = a10.c(n.c(a10.a(), n0.n(z.class)), zVar).getBytes(b.f43366b);
            return new x(new y("application/json", (String) null, SentryItemType.Event, (String) null, bytes.length), bytes);
        }
    }

    public x(@NotNull y yVar, @NotNull byte[] bArr) {
        this.f33007a = yVar;
        this.f33008b = bArr;
    }

    @NotNull
    public final byte[] a() {
        return this.f33008b;
    }

    @NotNull
    public final y b() {
        return this.f33007a;
    }
}
